package org.quelea.planningcenter.auth;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class TokenManagementTest {
    @Test void introspectsActiveAndInactiveTokensAndReportsErrors() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        AtomicReference<String> reply = new AtomicReference<>("{\"active\":true,\"scope\":\"services\",\"client_id\":\"id\",\"exp\":100}");
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/oauth/introspect", exchange -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] b = new byte[128]; int n;
            while ((n = exchange.getRequestBody().read(b)) != -1) body.write(b, 0, n);
            request.set(new String(body.toByteArray(), StandardCharsets.UTF_8));
            byte[] data = reply.get().getBytes(StandardCharsets.UTF_8); exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        }); server.start();
        try {
            TokenManagementClient client = new TokenManagementClient(URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/oauth/"), HttpClient.newHttpClient());
            TokenIntrospection active = client.introspect(new ClientDetails("id", "secret"), "token");
            assertTrue(active.isActive()); assertEquals("services", active.getScope()); assertEquals(Long.valueOf(100), active.getExpiresAt());
            assertTrue(request.get().contains("token=token")); assertTrue(request.get().contains("client_id=id"));
            reply.set("{\"active\":false}"); assertFalse(client.introspect(new ClientDetails("id", "secret"), "old").isActive());
            reply.set("invalid"); assertThrows(java.io.IOException.class, () -> client.introspect(new ClientDetails("id", "secret"), "x"));
        } finally { server.stop(0); }
    }
    @Test void revokesTokensAndReportsServerErrors() throws Exception {
        AtomicReference<String> request = new AtomicReference<>(); java.util.concurrent.atomic.AtomicInteger status = new java.util.concurrent.atomic.AtomicInteger(200);
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/oauth/revoke", exchange -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] b = new byte[128]; int n;
            while ((n = exchange.getRequestBody().read(b)) != -1) body.write(b, 0, n);
            request.set(new String(body.toByteArray(), StandardCharsets.UTF_8));
            byte[] data = "{}".getBytes(StandardCharsets.UTF_8); exchange.sendResponseHeaders(status.get(), data.length); exchange.getResponseBody().write(data); exchange.close();
        }); server.start();
        try {
            TokenManagementClient client = new TokenManagementClient(URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/oauth/"), HttpClient.newHttpClient());
            client.revoke(new ClientDetails("id", "secret"), "token", TokenManagementClient.TokenType.REFRESH_TOKEN);
            assertTrue(request.get().contains("token=token")); assertTrue(request.get().contains("token_type_hint=refresh_token"));
            status.set(400);
            assertThrows(java.io.IOException.class, () -> client.revoke(new ClientDetails("id", "secret"), "token", TokenManagementClient.TokenType.ACCESS_TOKEN));
        } finally { server.stop(0); }
    }
}
