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

@Builder
public class OAuthRedirectFlow {

    @Builder.Default
    private final TokenClient tokenClient = new TokenClient();

    @Builder.Default
    private final String base = "https://api.planningcenteronline.com/";
    @Builder.Default
    private final String scope = "services";
    private final ClientDetails clientDetails;
    private final String redirect;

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
