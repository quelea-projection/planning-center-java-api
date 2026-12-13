package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.time.Duration;

/** OAuth token management operations. */
public class TokenManagementClient {
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    private final URI base;
    private final HttpClient client;
    private final Duration requestTimeout;

    /** Creates a client for Planning Center's OAuth management endpoints. */
    public TokenManagementClient() {
        this(URI.create("https://api.planningcenteronline.com/oauth/"), AuthHttp.newClient());
    }

    TokenManagementClient(URI base, HttpClient client) {
        this(base, client, AuthHttp.REQUEST_TIMEOUT);
    }

    TokenManagementClient(URI base, HttpClient client, Duration requestTimeout) {
        this.base = base;
        this.client = client;
        this.requestTimeout = requestTimeout;
    }

    /** Token kind supplied as a hint to the revocation endpoint. */
    public enum TokenType {
        /** An OAuth access token. */
        ACCESS_TOKEN("access_token"),
        /** An OAuth refresh token. */
        REFRESH_TOKEN("refresh_token");
        private final String hint;
        TokenType(String hint) { this.hint = hint; }
    }

    /**
     * Revokes the supplied token; success also covers an already-revoked token.
     * @param credentials OAuth application credentials
     * @param token token to revoke
     * @param type token type hint
     * @throws IOException if the request fails or returns an unsuccessful status
     */
    public void revoke(ClientDetails credentials, String token, TokenType type) throws IOException {
        String form = AuthHttp.form("token", token, "token_type_hint", java.util.Objects.requireNonNull(type, "type").hint,
                "client_id", credentials.getClientId(), "client_secret", credentials.getClientSecret());
        HttpResponse<byte[]> response = AuthHttp.post(client, base.resolve("revoke"), form, requestTimeout);
        if (!AuthHttp.successful(response.statusCode())) throw new IOException("Token revocation failed with HTTP " + response.statusCode());
    }

    /**
     * Retrieves metadata about a token.
     * @param credentials OAuth application credentials
     * @param token token to inspect
     * @return introspection response, including whether the token is active
     * @throws IOException if the request fails or its response cannot be read
     */
    public TokenIntrospection introspect(ClientDetails credentials, String token) throws IOException {
        String form = AuthHttp.form("token", token, "client_id", credentials.getClientId(), "client_secret", credentials.getClientSecret());
        HttpResponse<byte[]> response = AuthHttp.post(client, base.resolve("introspect"), form, requestTimeout);
        if (!AuthHttp.successful(response.statusCode()) || response.body() == null) {
            throw new IOException("Token introspection failed with HTTP " + response.statusCode());
        }
        return MAPPER.readValue(response.body(), TokenIntrospection.class);
    }
}
