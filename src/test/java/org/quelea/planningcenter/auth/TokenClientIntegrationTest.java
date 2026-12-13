package org.quelea.planningcenter.auth;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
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
            TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token", HttpClient.newHttpClient());
            RefreshToken result = client.getNewRefreshToken(new ClientDetails("client", "secret"), new RefreshToken("old-token"));
            assertEquals("new-access", result.getAccessToken());
            assertEquals("new-refresh", result.getRefreshToken());
            assertEquals(7200, result.getExpiresInSeconds());
            assertTrue(body.get().contains("grant_type=refresh_token"));
            assertTrue(body.get().contains("refresh_token=old-token"));
            assertTrue(body.get().contains("client_id=client"));
        } finally { server.stop(0); }
    }
    @Test void rejectsIncompleteAndMalformedSuccessResponses() throws Exception {
        AtomicReference<String> response = new AtomicReference<>("{\"access_token\":\"only\"}");
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/token", exchange -> {
            byte[] bytes = response.get().getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token", HttpClient.newHttpClient());
            assertThrows(java.io.UncheckedIOException.class, () -> client.getNewRefreshToken(new ClientDetails("id", "secret"), new RefreshToken("old")));
            response.set("not-json");
            assertThrows(java.io.UncheckedIOException.class, () -> client.getNewRefreshToken(new ClientDetails("id", "secret"), new RefreshToken("old")));
        } finally { server.stop(0); }
    }
    @Test void authorizationCodeExchangeSendsVerifier() throws Exception {
        AtomicReference<String> body = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/token", exchange -> {
            java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[256]; int n;
            while ((n = exchange.getRequestBody().read(buffer)) != -1) output.write(buffer, 0, n);
            body.set(new String(output.toByteArray(), StandardCharsets.UTF_8));
            byte[] bytes = "{\"access_token\":\"a\",\"refresh_token\":\"r\",\"expires_in\":7200}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token", HttpClient.newHttpClient());
            assertEquals("a", client.getNewRefreshToken(new ClientDetails("id", "secret"), "http://localhost/callback", "the-code", "the-verifier").getAccessToken());
            assertTrue(body.get().contains("grant_type=authorization_code")); assertTrue(body.get().contains("code=the-code")); assertTrue(body.get().contains("code_verifier=the-verifier"));
        } finally { server.stop(0); }
    }
    @Test void formEncodingPreservesReservedAndNonAsciiCharacters() throws Exception {
        AtomicReference<String> body = new AtomicReference<>();
        AtomicReference<String> contentType = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/token", exchange -> {
            body.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            contentType.set(exchange.getRequestHeaders().getFirst("Content-Type"));
            byte[] bytes = "{\"access_token\":\"a\",\"refresh_token\":\"r\",\"expires_in\":7200}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.close();
        });
        server.start();
        try {
            TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token", HttpClient.newHttpClient());
            client.getNewRefreshToken(new ClientDetails("clïent+id", "a&b=c +"), "http://localhost/callback?a=1&b=two", "code+&é", "v erifier");
            URI encoded = URI.create("http://localhost/?" + body.get());
            assertEquals("application/x-www-form-urlencoded", contentType.get());
            assertEquals("clïent+id", TestUrls.queryParameter(encoded, "client_id"));
            assertEquals("a&b=c +", TestUrls.queryParameter(encoded, "client_secret"));
            assertEquals("http://localhost/callback?a=1&b=two", TestUrls.queryParameter(encoded, "redirect_uri"));
            assertEquals("code+&é", TestUrls.queryParameter(encoded, "code"));
            assertEquals("v erifier", TestUrls.queryParameter(encoded, "code_verifier"));
        } finally { server.stop(0); }
    }
    @Test void interruptedTokenExchangeRestoresInterruptStatus() throws Exception {
        CountDownLatch requestReceived = new CountDownLatch(1);
        CountDownLatch releaseResponse = new CountDownLatch(1);
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/token", exchange -> {
            requestReceived.countDown();
            try {
                releaseResponse.await(5, TimeUnit.SECONDS);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            } finally {
                exchange.close();
            }
        });
        server.start();
        TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token", HttpClient.newHttpClient());
        AtomicReference<Throwable> error = new AtomicReference<>();
        AtomicBoolean interrupted = new AtomicBoolean();
        Thread worker = new Thread(() -> {
            try {
                client.getNewRefreshToken(new ClientDetails("id", "secret"), new RefreshToken("refresh"));
            } catch (Throwable ex) {
                error.set(ex);
                interrupted.set(Thread.currentThread().isInterrupted());
            }
        });
        worker.start();
        try {
            assertTrue(requestReceived.await(5, TimeUnit.SECONDS));
            worker.interrupt();
            worker.join(5000);
            assertFalse(worker.isAlive());
            assertInstanceOf(java.io.UncheckedIOException.class, error.get());
            assertTrue(interrupted.get());
        } finally {
            releaseResponse.countDown();
            worker.interrupt();
            worker.join(5000);
            server.stop(0);
        }
    }
    @Test void tokenRequestDoesNotForwardCredentialsToRedirect() throws Exception {
        AtomicBoolean redirected = new AtomicBoolean();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/token", exchange -> {
            exchange.getResponseHeaders().set("Location", "http://127.0.0.1:" + server.getAddress().getPort() + "/capture");
            exchange.sendResponseHeaders(307, -1);
            exchange.close();
        });
        server.createContext("/capture", exchange -> {
            redirected.set(true);
            exchange.sendResponseHeaders(200, -1);
            exchange.close();
        });
        server.start();
        try {
            TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token", AuthHttp.newClient());
            assertThrows(java.io.UncheckedIOException.class,
                    () -> client.getNewRefreshToken(new ClientDetails("id", "secret"), new RefreshToken("refresh")));
            assertFalse(redirected.get(), "OAuth credentials must not be forwarded to a redirect");
        } finally { server.stop(0); }
    }
}
