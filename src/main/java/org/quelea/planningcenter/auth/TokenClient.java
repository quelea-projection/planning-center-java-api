package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.Call;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import java.io.IOException;
import java.io.UncheckedIOException;

import static com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;

public class TokenClient {

    private final String tokenUrl;
    private final OkHttpClient client;

    public TokenClient() {
        this("https://api.planningcenteronline.com/oauth/token", new OkHttpClient());
    }

    TokenClient(String tokenUrl, OkHttpClient client) {
        this.tokenUrl = tokenUrl;
        this.client = client;
    }

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .configure(FAIL_ON_UNKNOWN_PROPERTIES, false)
            .enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);

    public RefreshToken getNewRefreshToken(ClientDetails clientDetails, String redirectUri, String code) {
        return getNewRefreshToken(clientDetails, redirectUri, code, null);
    }

    public RefreshToken getNewRefreshToken(ClientDetails clientDetails, String redirectUri, String code, String verifier) {
        FormBody.Builder builder = new FormBody.Builder()
                .add("grant_type", "authorization_code")
                .add("code", code)
                .add("client_id", clientDetails.getClientId())
                .add("client_secret", clientDetails.getClientSecret())
                .add("redirect_uri", redirectUri);
        if (verifier != null) {
            builder.add("code_verifier", verifier);
        }
        return makeRequest(builder.build());
    }

    public RefreshToken getNewRefreshToken(ClientDetails clientDetails, RefreshToken refreshToken) {
        RequestBody formBody = new FormBody.Builder()
                .add("grant_type", "refresh_token")
                .add("refresh_token", refreshToken.getRefreshToken())
                .add("client_id", clientDetails.getClientId())
                .add("client_secret", clientDetails.getClientSecret())
                .build();

        return makeRequest(formBody);
    }

    private RefreshToken makeRequest(RequestBody formBody) {
        Request request = new Request.Builder()
                .url(tokenUrl)
                .post(formBody)
                .build();

        Call call = client.newCall(request);

        try (okhttp3.Response response = call.execute()) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("Token request failed with HTTP " + response.code());
            }
            RefreshToken result = OBJECT_MAPPER.readValue(response.body().charStream(), RefreshToken.class);
            if (result.getAccessToken() == null || result.getRefreshToken() == null || result.getExpiresInSeconds() <= 0) {
                throw new IOException("Token response is missing required fields");
            }
            return result;
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }
}
