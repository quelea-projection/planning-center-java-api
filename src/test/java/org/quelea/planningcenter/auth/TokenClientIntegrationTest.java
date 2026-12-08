package org.quelea.planningcenter.auth;

import com.sun.net.httpserver.HttpServer;
import okhttp3.OkHttpClient;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class TokenClientIntegrationTest {
    @Test void exchangesRefreshTokenAndReadsReturnedCredentials() throws Exception {
        AtomicReference<String> body = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/token", exchange -> {
            java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
            byte[] chunk = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(chunk)) != -1) buffer.write(chunk, 0, count);
            body.set(new String(buffer.toByteArray(), StandardCharsets.UTF_8));
            byte[] response = "{\"access_token\":\"new-access\",\"refresh_token\":\"new-refresh\",\"expires_in\":7200,\"created_at\":1700000000}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response); exchange.close();
        });
        server.start();
        try {
            TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token", new OkHttpClient());
            RefreshToken result = client.getNewRefreshToken(new ClientDetails("client", "secret"), new RefreshToken("old-token"));
            assertEquals("new-access", result.getAccessToken());
            assertEquals("new-refresh", result.getRefreshToken());
            assertEquals(7200, result.getExpiresInSeconds());
            assertTrue(body.get().contains("grant_type=refresh_token"));
            assertTrue(body.get().contains("refresh_token=old-token"));
            assertTrue(body.get().contains("client_id=client"));
        } finally { server.stop(0); }
    }
}
