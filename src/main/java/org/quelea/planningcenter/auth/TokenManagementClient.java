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

    public TokenManagementClient() {
        this(HttpUrl.get("https://api.planningcenteronline.com/oauth/"), new OkHttpClient());
    }

    TokenManagementClient(HttpUrl base, OkHttpClient client) {
        this.base = base;
        this.client = client;
    }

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
