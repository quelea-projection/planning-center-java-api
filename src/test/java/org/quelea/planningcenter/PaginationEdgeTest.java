package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.*;
import org.quelea.planningcenter.util.Pagination;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class PaginationEdgeTest {
    private HttpServer server;
    private PlanningCenterClient client;
    private AtomicReference<String> next = new AtomicReference<>();
    private AtomicInteger status = new AtomicInteger(200);
    private AtomicInteger calls = new AtomicInteger();
    private AtomicInteger failAfter = new AtomicInteger(Integer.MAX_VALUE);
    @BeforeEach void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            int count = calls.incrementAndGet();
            int code = count > failAfter.get() ? 503 : status.get();
            String body = code == 200 ? "{\"data\":[],\"links\":{\"next\":\"" + next.get() + "\"}}" : "{\"errors\":[]}";
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(code, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
    }
    @AfterEach void stop() { server.stop(0); }
    @Test void rejectsRepeatedOffsets() {
        next.set("?offset=1");
        IOException error = assertThrows(IOException.class, () -> Pagination.getAll(Collections.emptyMap(), client.services().songs().api()::get));
        assertTrue(error.getMessage().contains("offset")); assertEquals(2, calls.get());
    }
    @Test void rejectsOtherOriginsPathsAndInvalidOffsets() {
        for (String link : new String[]{"http://example.com/services/v2/songs/?offset=1", "/other?offset=1", "?offset=no", "?per_page=2"}) {
            next.set(link);
            assertThrows(IOException.class, () -> Pagination.getAll(Collections.emptyMap(), client.services().songs().api()::get), link);
        }
        assertEquals(4, calls.get());
    }
    @Test void throwsOnFailedPage() {
        next.set("?offset=1"); failAfter.set(1); IOException error = assertThrows(IOException.class, () -> Pagination.getAll(Collections.emptyMap(), client.services().songs().api()::get));
        assertTrue(error.getMessage().contains("503")); assertEquals(2, calls.get());
    }
    @Test void acceptsAbsoluteNextLinkWithoutTrailingSlash() throws Exception {
        int port = server.getAddress().getPort();
        next.set("http://127.0.0.1:" + port + "/services/v2/songs?offset=1");
        assertThrows(IOException.class, () -> Pagination.getAll(Collections.emptyMap(), client.services().songs().api()::get));
        assertEquals(2, calls.get(), "absolute link should be followed before the repeated offset is rejected");
    }
}
