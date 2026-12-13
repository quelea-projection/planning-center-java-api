package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.time.Duration;

import static com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;

/** Synchronous OAuth authorization-code and refresh-token exchanges. */
public class TokenClient {

    private final String tokenUrl;
    private final HttpClient client;
    private final Duration requestTimeout;

    /** Creates a client for Planning Center's token endpoint. */
    public TokenClient() {
        this("https://api.planningcenteronline.com/oauth/token", AuthHttp.newClient());
    }

    TokenClient(String tokenUrl, HttpClient client) {
        this(tokenUrl, client, AuthHttp.REQUEST_TIMEOUT);
    }

    TokenClient(String tokenUrl, HttpClient client, Duration requestTimeout) {
        this.tokenUrl = tokenUrl;
        this.client = client;
        this.requestTimeout = requestTimeout;
    }

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .configure(FAIL_ON_UNKNOWN_PROPERTIES, false)
            .enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);

    /**
     * Exchanges an authorization code without a PKCE verifier.
     * @param clientDetails OAuth application credentials
     * @param redirectUri redirect URI used for authorization
     * @param code authorization code
     * @return token response
     * @throws UncheckedIOException if the request fails or its response is invalid
     */
    public RefreshToken getNewRefreshToken(ClientDetails clientDetails, String redirectUri, String code) {
        return getNewRefreshToken(clientDetails, redirectUri, code, null);
    }

    /**
     * Exchanges an authorization code, optionally with a PKCE verifier.
     * @param clientDetails OAuth application credentials
     * @param redirectUri redirect URI used for authorization
     * @param code authorization code
     * @param verifier PKCE verifier, or null to omit it
     * @return token response
     * @throws UncheckedIOException if the request fails or its response is invalid
     */
    public RefreshToken getNewRefreshToken(ClientDetails clientDetails, String redirectUri, String code, String verifier) {
        String form = AuthHttp.form("grant_type", "authorization_code", "code", code,
                "client_id", clientDetails.getClientId(), "client_secret", clientDetails.getClientSecret(),
                "redirect_uri", redirectUri);
        if (verifier != null) form += "&" + AuthHttp.form("code_verifier", verifier);
        return makeRequest(form);
    }

    /**
     * Exchanges a refresh token for a new token response.
     * @param clientDetails OAuth application credentials
     * @param refreshToken current refresh token
     * @return replacement token response
     * @throws UncheckedIOException if the request fails or its response is invalid
     */
    public RefreshToken getNewRefreshToken(ClientDetails clientDetails, RefreshToken refreshToken) {
        return makeRequest(AuthHttp.form("grant_type", "refresh_token", "refresh_token", refreshToken.getRefreshToken(),
                "client_id", clientDetails.getClientId(), "client_secret", clientDetails.getClientSecret()));
    }

    private RefreshToken makeRequest(String formBody) {
        try {
            HttpResponse<byte[]> response = AuthHttp.post(client, URI.create(tokenUrl), formBody, requestTimeout);
            if (!AuthHttp.successful(response.statusCode()) || response.body() == null) {
                throw new IOException("Token request failed with HTTP " + response.statusCode());
            }
            RefreshToken result = OBJECT_MAPPER.readValue(response.body(), RefreshToken.class);
            if (result.getAccessToken() == null || result.getRefreshToken() == null || result.getExpiresInSeconds() <= 0) {
                throw new IOException("Token response is missing required fields");
            }
            return result;
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }
}
