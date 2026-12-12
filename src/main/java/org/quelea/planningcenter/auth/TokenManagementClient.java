package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import java.io.IOException;

/** OAuth token management operations. */
public class TokenManagementClient {
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    private final HttpUrl base;
    private final OkHttpClient client;

    /** Creates a client for Planning Center's OAuth management endpoints. */
    public TokenManagementClient() {
        this(HttpUrl.get("https://api.planningcenteronline.com/oauth/"), new OkHttpClient());
    }

    TokenManagementClient(HttpUrl base, OkHttpClient client) {
        this.base = base;
        this.client = client;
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
        FormBody form = new FormBody.Builder().add("token", token)
                .add("token_type_hint", java.util.Objects.requireNonNull(type, "type").hint)
                .add("client_id", credentials.getClientId()).add("client_secret", credentials.getClientSecret()).build();
        Request request = new Request.Builder().url(base.resolve("revoke")).post(form).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Token revocation failed with HTTP " + response.code());
        }
    }

    /**
     * Retrieves metadata about a token.
     * @param credentials OAuth application credentials
     * @param token token to inspect
     * @return introspection response, including whether the token is active
     * @throws IOException if the request fails or its response cannot be read
     */
    public TokenIntrospection introspect(ClientDetails credentials, String token) throws IOException {
        FormBody form = new FormBody.Builder().add("token", token)
                .add("client_id", credentials.getClientId()).add("client_secret", credentials.getClientSecret()).build();
        Request request = new Request.Builder().url(base.resolve("introspect")).post(form).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("Token introspection failed with HTTP " + response.code());
            }
            return MAPPER.readValue(response.body().charStream(), TokenIntrospection.class);
        }
    }
}
