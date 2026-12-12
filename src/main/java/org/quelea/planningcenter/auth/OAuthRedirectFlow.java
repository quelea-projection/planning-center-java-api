package org.quelea.planningcenter.auth;

import lombok.Builder;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;

/**
 * OAuth authorization-code flow helper. Build with application credentials and
 * a registered redirect URI; the default scope is {@code services}.
 * {@link #listenLocally(Duration, RedirectUrlCallback)} uses state and PKCE,
 * starts a loopback listener, and exchanges the received code synchronously.
 */
@Builder
public class OAuthRedirectFlow {

    /**
     * Client used for token exchanges.
     * @param tokenClient token exchange client
     */
    @Builder.Default
    private final TokenClient tokenClient = new TokenClient();

    /**
     * Base URL used to build the authorization URL.
     * @param base authorization server base URL, including the trailing slash
     */
    @Builder.Default
    private final String base = "https://api.planningcenteronline.com/";
    /**
     * OAuth scope string, defaulting to {@code services}.
     * @param scope scope string to request
     */
    @Builder.Default
    private final String scope = "services";
    /**
     * OAuth application credentials.
     * @param clientDetails application credentials
     */
    private final ClientDetails clientDetails;
    /**
     * Registered OAuth redirect URI.
     * @param redirect registered redirect URI
     */
    private final String redirect;

    /**
     * Begins configuring an OAuth authorization flow.
     * @return a new flow builder
     */
    public static OAuthRedirectFlowBuilder builder() {
        return new OAuthRedirectFlowBuilder();
    }

    /** Builds an OAuth authorization flow. */
    public static class OAuthRedirectFlowBuilder {
        OAuthRedirectFlowBuilder() { }

        /**
         * Creates a flow, applying the default token client, base URL and scope
         * when they have not been supplied.
         * @return configured authorization flow
         */
        public OAuthRedirectFlow build() {
            TokenClient tokenClient$value = this.tokenClient$value;
            if (!this.tokenClient$set) tokenClient$value = OAuthRedirectFlow.$default$tokenClient();
            String base$value = this.base$value;
            if (!this.base$set) base$value = OAuthRedirectFlow.$default$base();
            String scope$value = this.scope$value;
            if (!this.scope$set) scope$value = OAuthRedirectFlow.$default$scope();
            return new OAuthRedirectFlow(tokenClient$value, base$value, scope$value, this.clientDetails, this.redirect);
        }
    }

    /**
     * Constructs an authorization URL with a fresh state value.
     * For a managed local flow prefer {@link #listenLocally(Duration, RedirectUrlCallback)},
     * which retains and validates its own state and uses PKCE.
     * @return authorization URL to open in a browser
     */
    public String getBrowserRedirectUrl() {
        return authorizationUrl(UUID.randomUUID().toString(), null);
    }

    private String authorizationUrl(String state, String challenge) {
        String url = base + "oauth/authorize?client_id=" + encode(clientDetails.getClientId())
                + "&redirect_uri=" + encode(redirect)
                + "&response_type=code&scope=" + encode(scope) + "&state=" + encode(state);
        return challenge == null ? url : url + "&code_challenge=" + encode(challenge)
                + "&code_challenge_method=S256";
    }

    private static String encode(String value) {
        try {
            return URLEncoder.encode(value, "UTF-8");
        } catch (UnsupportedEncodingException ex) {
            throw new IllegalStateException(ex);
        }
    }

    /**
     * Listens on loopback, asks the callback to open the authorization URL, and
     * exchanges a valid redirect for tokens. The redirect must be an HTTP
     * localhost or 127.0.0.1 URL with an explicit port.
     * @param timeout maximum time to wait for the redirect
     * @param callback opens or otherwise presents the authorization URL
     * @return token holder, or empty if no valid callback arrives before timeout
     * @throws IllegalArgumentException if the configured redirect is not a supported local URL
     * @throws java.io.UncheckedIOException if the listener or token exchange fails
     */
    public Optional<AuthToken> listenLocally(Duration timeout, RedirectUrlCallback callback) {
        URI uri = URI.create(redirect);
        boolean localHost = "localhost".equalsIgnoreCase(uri.getHost()) || "127.0.0.1".equals(uri.getHost());
        if (!"http".equalsIgnoreCase(uri.getScheme()) || !localHost || uri.getPort() < 1) {
            throw new IllegalArgumentException("Local redirect must be an HTTP localhost URL with an explicit port");
        }
        String state = UUID.randomUUID().toString();
        byte[] random = new byte[32];
        new SecureRandom().nextBytes(random);
        String verifier = Base64.getUrlEncoder().withoutPadding().encodeToString(random);
        String challenge;
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(verifier.getBytes(StandardCharsets.US_ASCII));
            challenge = Base64.getUrlEncoder().withoutPadding().encodeToString(digest);
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException(ex);
        }
        String path = uri.getPath().isEmpty() ? "/" : uri.getPath();
        return new LocalCodeServer(uri.getPort())
                .getCode(timeout, () -> callback.browseToUrl(authorizationUrl(state, challenge)), state, path)
                .map(c -> tokenClient.getNewRefreshToken(clientDetails, redirect, c, verifier))
                .map(t -> new AuthToken(clientDetails, t));
    }
}
