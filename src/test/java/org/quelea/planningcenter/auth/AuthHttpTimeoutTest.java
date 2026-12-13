package org.quelea.planningcenter.auth;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthHttpTimeoutTest {
    private static final Duration REQUEST_TIMEOUT = Duration.ofMillis(800);
    private static final ClientDetails CREDENTIALS = new ClientDetails("client", "secret");

    @Test void timesOutWhenServerNeverSendsHeaders() throws Exception {
        for (Operation operation : Operation.values()) assertTimesOut(operation, false);
    }

    @Test void timesOutWhenServerStallsAfterSendingHeadersAndBodyPrefix() throws Exception {
        for (Operation operation : Operation.values()) assertTimesOut(operation, true);
    }

    @Test void interruptionWhileReadingBodyRestoresInterruptStatus() throws Exception {
        CountDownLatch stalled = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/token", exchange -> {
            try {
                exchange.sendResponseHeaders(200, 100);
                exchange.getResponseBody().write('{');
                exchange.getResponseBody().flush();
                stalled.countDown();
                release.await(5, TimeUnit.SECONDS);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            } finally {
                exchange.close();
            }
        });
        server.start();
        TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token",
                HttpClient.newHttpClient());
        AtomicReference<Throwable> failure = new AtomicReference<>();
        AtomicBoolean interrupted = new AtomicBoolean();
        Thread worker = new Thread(() -> {
            try {
                client.getNewRefreshToken(CREDENTIALS, new RefreshToken("refresh"));
            } catch (Throwable ex) {
                failure.set(ex);
                interrupted.set(Thread.currentThread().isInterrupted());
            }
        });
        worker.start();
        try {
            assertTrue(stalled.await(5, TimeUnit.SECONDS));
            worker.interrupt();
            worker.join(5000);
            assertFalse(worker.isAlive());
            assertInstanceOf(UncheckedIOException.class, failure.get());
            assertTrue(interrupted.get());
        } finally {
            release.countDown();
            worker.interrupt();
            worker.join(5000);
            server.stop(0);
        }
    }

    private void assertTimesOut(Operation operation, boolean sendBodyPrefix) throws Exception {
        CountDownLatch stalled = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            try {
                exchange.getRequestBody().readAllBytes();
                if (sendBodyPrefix) {
                    exchange.sendResponseHeaders(200, 100);
                    exchange.getResponseBody().write('{');
                    exchange.getResponseBody().flush();
                }
                stalled.countDown();
                release.await(5, TimeUnit.SECONDS);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            } finally {
                exchange.close();
            }
        });
        server.start();
        try {
            URI base = URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/");
            HttpClient http = HttpClient.newHttpClient();
            assertTimeoutPreemptively(Duration.ofSeconds(5), () -> {
                if (operation == Operation.TOKEN) {
                    TokenClient client = new TokenClient(base.resolve("token").toString(), http, REQUEST_TIMEOUT);
                    UncheckedIOException error = assertThrows(UncheckedIOException.class,
                            () -> client.getNewRefreshToken(CREDENTIALS, new RefreshToken("refresh")));
                    assertInstanceOf(HttpTimeoutException.class, error.getCause());
                } else {
                    TokenManagementClient client = new TokenManagementClient(base, http, REQUEST_TIMEOUT);
                    IOException error = assertThrows(IOException.class, () -> {
                        if (operation == Operation.INTROSPECT) client.introspect(CREDENTIALS, "token");
                        else client.revoke(CREDENTIALS, "token", TokenManagementClient.TokenType.ACCESS_TOKEN);
                    });
                    assertInstanceOf(HttpTimeoutException.class, error);
                }
            });
            assertEquals(0, stalled.getCount(), "the server must reach the intended stall");
        } finally {
            release.countDown();
            server.stop(0);
        }
    }

    private enum Operation { TOKEN, INTROSPECT, REVOKE }
}
