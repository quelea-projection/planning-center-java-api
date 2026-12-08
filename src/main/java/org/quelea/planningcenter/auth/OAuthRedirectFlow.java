package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Builder;
import java.net.URI;
import java.time.Duration;
import java.util.Optional;

import static com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;

@Builder
public class OAuthRedirectFlow {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper().configure(FAIL_ON_UNKNOWN_PROPERTIES, false);
    private static final TokenClient TOKEN_CLIENT = new TokenClient();

    @Builder.Default
    private final String base = "https://api.planningcenteronline.com/";
    private final ClientDetails clientDetails;
    private final String redirect;
    @Builder.Default
    private final String state = java.util.UUID.randomUUID().toString();

    public String getBrowserRedirectUrl() {
        return base + "oauth/authorize?client_id=" + encode(clientDetails.getClientId()) + "&redirect_uri=" + encode(redirect) + "&response_type=code&scope=services&state=" + encode(state);
    }

    private static String encode(String value) {
        try { return java.net.URLEncoder.encode(value, "UTF-8"); }
        catch (java.io.UnsupportedEncodingException ex) { throw new IllegalStateException(ex); }
    }

    public Optional<AuthToken> listenLocally(Duration timeout, RedirectUrlCallback callback) {
        return new LocalCodeServer(URI.create(redirect).getPort())
                .getCode(timeout, () -> callback.browseToUrl(getBrowserRedirectUrl()), state)
                .map(c -> TOKEN_CLIENT.getNewRefreshToken(clientDetails, redirect, c))
                .map(t -> new AuthToken(clientDetails, t));
    }
}
