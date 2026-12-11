package org.quelea.planningcenter.auth;

import lombok.Builder;
import java.net.URI;
import java.time.Duration;
import java.util.Optional;


@Builder
public class OAuthRedirectFlow {

    @Builder.Default
    private final TokenClient tokenClient = new TokenClient();

    @Builder.Default
    private final String base = "https://api.planningcenteronline.com/";
    private final ClientDetails clientDetails;
    private final String redirect;

    public String getBrowserRedirectUrl() {
        return authorizationUrl(java.util.UUID.randomUUID().toString(), null);
    }

    private String authorizationUrl(String state, String challenge) {
        return base + "oauth/authorize?client_id=" + encode(clientDetails.getClientId()) + "&redirect_uri=" + encode(redirect) + "&response_type=code&scope=services&state=" + encode(state) + (challenge == null ? "" : "&code_challenge=" + encode(challenge) + "&code_challenge_method=S256");
    }

    private static String encode(String value) {
        try { return java.net.URLEncoder.encode(value, "UTF-8"); }
        catch (java.io.UnsupportedEncodingException ex) { throw new IllegalStateException(ex); }
    }

    public Optional<AuthToken> listenLocally(Duration timeout, RedirectUrlCallback callback) {
        URI uri = URI.create(redirect);
        if (!"http".equalsIgnoreCase(uri.getScheme()) || !("localhost".equalsIgnoreCase(uri.getHost()) || "127.0.0.1".equals(uri.getHost())) || uri.getPort() < 1) {
            throw new IllegalArgumentException("Local redirect must be an HTTP localhost URL with an explicit port");
        }
        String state = java.util.UUID.randomUUID().toString();
        byte[] random = new byte[32];
        new java.security.SecureRandom().nextBytes(random);
        String verifier = java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(random);
        String challenge;
        try {
            challenge = java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(java.security.MessageDigest.getInstance("SHA-256").digest(verifier.getBytes(java.nio.charset.StandardCharsets.US_ASCII)));
        } catch (java.security.NoSuchAlgorithmException ex) { throw new IllegalStateException(ex); }
        String path = uri.getPath().isEmpty() ? "/" : uri.getPath();
        return new LocalCodeServer(uri.getPort())
                .getCode(timeout, () -> callback.browseToUrl(authorizationUrl(state, challenge)), state, path)
                .map(c -> tokenClient.getNewRefreshToken(clientDetails, redirect, c, verifier))
                .map(t -> new AuthToken(clientDetails, t));
    }
}
