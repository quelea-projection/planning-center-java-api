package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.auth.*;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.*;
import static org.junit.jupiter.api.Assertions.*;

class ClientBehaviorTest {
    @Test void customTimeoutStopsAnUnresponsiveApiExchange() throws Exception {
        CountDownLatch requestReceived = new CountDownLatch(1);
        CountDownLatch releaseResponse = new CountDownLatch(1);
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requestReceived.countDown();
            try {
                releaseResponse.await(10, TimeUnit.SECONDS);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            } finally {
                exchange.close();
            }
        });
        server.start();
        try {
            String baseUrl = "http://127.0.0.1:" + server.getAddress().getPort() + "/";
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken(
                    "id", "secret", baseUrl, Duration.ofSeconds(1));
            assertTimeoutPreemptively(Duration.ofSeconds(4), () ->
                    assertThrows(IOException.class, () -> client.services().api().get().execute()));
            assertEquals(0, requestReceived.getCount(), "the server received the request");
        } finally {
            releaseResponse.countDown();
            server.stop(0);
        }
    }

    @Test void configuredTimeoutMustBePositiveForBothAuthenticationMethods() {
        AuthToken token = new AuthToken(new ClientDetails("id", "secret"), new RefreshToken("refresh"));
        assertThrows(NullPointerException.class, () -> new PlanningCenterClient(token, (Duration) null));
        assertThrows(IllegalArgumentException.class, () -> new PlanningCenterClient(token, Duration.ZERO));
        assertThrows(IllegalArgumentException.class, () -> new PlanningCenterClient(token, Duration.ofSeconds(-1)));
        assertThrows(NullPointerException.class, () -> PlanningCenterClient.withPersonalAccessToken("id", "secret", (Duration) null));
        assertThrows(IllegalArgumentException.class, () -> PlanningCenterClient.withPersonalAccessToken("id", "secret", Duration.ZERO));
        assertThrows(IllegalArgumentException.class, () -> PlanningCenterClient.withPersonalAccessToken("id", "secret", Duration.ofSeconds(-1)));
    }

    @Test void pathIdentifiersAreEncodedAsSingleSegments() {
        PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret");
        String path = client.services().song("a/b?x=# %")
                .arrangement("one two").api().get().request().url().encodedPath();
        assertEquals("/services/v2/songs/a%2Fb%3Fx%3D%23%20%25/arrangements/one%20two/", path);
        assertThrows(IllegalArgumentException.class, () -> client.services().song(".."));
        assertThrows(IllegalArgumentException.class, () -> client.services().song(""));
        assertThrows(NullPointerException.class, () -> client.services().song(null));
    }
    @Test void sendsBearerAndPreservesErrorsAndConnectivity() throws Exception {
        AtomicInteger status = new AtomicInteger(200); AtomicReference<String> authorization = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            authorization.set(exchange.getRequestHeaders().getFirst("Authorization"));
            byte[] body = (status.get() == 200 ? "{\"data\":{\"type\":\"Organization\",\"id\":\"1\",\"attributes\":{}}}" : "{\"errors\":[]}").getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Retry-After", "17"); exchange.sendResponseHeaders(status.get(), body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        RefreshToken token = new RefreshToken("refresh"); token.setAccessToken("access"); token.setCreatedAt(Instant.now().getEpochSecond()); token.setExpiresInSeconds(7200);
        PlanningCenterClient client = new PlanningCenterClient(new AuthToken(new ClientDetails("id", "secret"), token), "http://127.0.0.1:" + server.getAddress().getPort() + "/");
        try {
            assertTrue(client.isConnected()); assertEquals("Bearer access", authorization.get());
            status.set(401); assertFalse(client.isConnected()); assertEquals(401, client.services().api().get().execute().code());
            status.set(429); org.quelea.planningcenter.http.ApiResponse<?> response = client.services().api().get().execute();
            assertEquals(429, response.code()); assertEquals("17", response.headers().get("Retry-After")); assertNotNull(response.errorBody());
        } finally { server.stop(0); }
        assertFalse(client.isConnected());
    }
    @Test void personalAccessTokenUsesBasicAuthentication() throws Exception {
        AtomicReference<String> authorization = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            authorization.set(exchange.getRequestHeaders().getFirst("Authorization"));
            byte[] body = "{\"data\":{\"type\":\"Organization\",\"id\":\"1\",\"attributes\":{}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("identifier", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertTrue(client.isConnected()); assertEquals("Basic aWRlbnRpZmllcjpzZWNyZXQ=", authorization.get());
        } finally { server.stop(0); }
    }
    @Test void rawRequestsUseAuthenticationAndRejectAnotherOrigin() throws Exception {
        AtomicReference<String> auth = new AtomicReference<>(); AtomicReference<String> path = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            auth.set(exchange.getRequestHeaders().getFirst("Authorization")); path.set(exchange.getRequestURI().toString());
            byte[] body = "{\"data\":[]}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            try (org.quelea.planningcenter.http.ApiResponse<org.quelea.planningcenter.http.ApiResponseBody> response = client.request("GET", "/people/v2/people?per_page=2", null).execute()) {
                assertEquals(200, response.code()); assertEquals("{\"data\":[]}", response.body().string());
            }
            assertEquals("Basic aWQ6c2VjcmV0", auth.get());
            assertEquals("/people/v2/people?per_page=2", path.get());
            assertThrows(IllegalArgumentException.class, () -> client.request("GET", "https://example.com/steal", null));
            assertThrows(IllegalArgumentException.class, () -> client.request("GET", "//evil.example/path", null));
        } finally { server.stop(0); }
    }
}
