package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.*;
import org.quelea.planningcenter.util.RateLimitRetry;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import static org.junit.jupiter.api.Assertions.*;

class RateLimitRetryEdgeTest {
    private HttpServer server;
    private PlanningCenterClient client;
    private AtomicReference<String> retryAfter = new AtomicReference<>();
    private AtomicInteger requests = new AtomicInteger();
    @BeforeEach void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.incrementAndGet(); String header = retryAfter.get();
            if (header != null) exchange.getResponseHeaders().add("Retry-After", header);
            byte[] body = "{\"errors\":[]}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(429, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
    }
    @AfterEach void stop() { server.stop(0); }
    @Test void returnsResponseWhenHeaderIsMissingOrInvalid() throws Exception {
        for (String value : new String[]{"missing", "-1", "oops", "999999999999999999999999"}) {
            retryAfter.set(value.equals("missing") ? null : value);
            org.quelea.planningcenter.http.ApiResponse<?> response = RateLimitRetry.execute(client.services().api().get(), 2);
            assertEquals(429, response.code()); response.errorBody().close();
        }
        assertEquals(4, requests.get());
    }
    @Test void refusesNonGetBeforeSending() {
        assertThrows(IllegalArgumentException.class, () -> RateLimitRetry.execute(client.services().media("1").attachment("2").api().open(), 2));
        assertEquals(0, requests.get());
    }
    @Test void interruptionRestoresInterruptFlag() throws Exception {
        retryAfter.set("30");
        AtomicReference<Throwable> failure = new AtomicReference<>(); AtomicBoolean interrupted = new AtomicBoolean();
        Thread thread = new Thread(() -> {
            try { RateLimitRetry.execute(client.services().api().get(), 1); }
            catch (Throwable ex) { failure.set(ex); interrupted.set(Thread.currentThread().isInterrupted()); }
        });
        thread.start();
        try {
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
            boolean retrySleepStarted = false;
            while (thread.isAlive() && System.nanoTime() < deadline) {
                StackTraceElement[] stack = thread.getStackTrace();
                boolean inSleep = false;
                boolean inRetry = false;
                for (StackTraceElement frame : stack) {
                    inSleep |= frame.getClassName().equals(Thread.class.getName()) && frame.getMethodName().equals("sleep");
                    inRetry |= frame.getClassName().equals(RateLimitRetry.class.getName()) && frame.getMethodName().equals("execute");
                }
                if (inSleep && inRetry) {
                    retrySleepStarted = true;
                    break;
                }
                Thread.sleep(1);
            }
            assertTrue(retrySleepStarted, "retry did not enter its sleep before the deadline");
            thread.interrupt(); thread.join(5000);
            assertFalse(thread.isAlive()); assertTrue(failure.get() instanceof java.io.IOException); assertTrue(interrupted.get()); assertEquals(1, requests.get());
        } finally { thread.interrupt(); thread.join(5000); }
    }
}
