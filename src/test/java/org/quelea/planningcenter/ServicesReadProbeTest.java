package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServicesReadProbeTest {
    @Test void checksOnlyReadsAndRedactsPayloadsAndIds() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            requests.add(e.getRequestMethod() + " " + e.getRequestURI().toString());
            String path = e.getRequestURI().getPath();
            int status = path.equals("/services/v2/chats") ? 404 : 200;
            String body = path.equals("/services/v2/chat") ? "{\"data\":[{\"type\":\"Chat\",\"id\":\"private id\",\"attributes\":{\"payload\":\"private content\"}}]}"
                    : path.equals("/services/v2/plans") ? "{\"data\":[]}"
                    : path.startsWith("/services/v2/chat/") ? "{\"data\":{\"type\":\"Chat\",\"id\":\"private id\"}}" : "{}";
            byte[] data = body.getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(status, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            List<String> results = ServicesReadProbe.run(client);
            assertEquals(Arrays.asList("chat collection: HTTP 200, array (Chat)", "chat individual: HTTP 200, resource (Chat)",
                    "chats collection: HTTP 404, no data", "chats individual: not checked (no resource ID)",
                    "plans collection: HTTP 200, array (empty)", "plans individual: not checked (no resource ID)"), results);
            assertTrue(requests.stream().allMatch(value -> value.startsWith("GET ")));
            assertTrue(requests.contains("GET /services/v2/chat/private%20id"));
            assertFalse(results.toString().contains("private"));
        } finally { server.stop(0); }
    }

    @Test void refusesToProbeWhenAuthenticationFails() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        List<String> paths = new ArrayList<>();
        server.createContext("/", e -> { paths.add(e.getRequestURI().getPath()); e.sendResponseHeaders(401, -1); e.close(); });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertThrows(java.io.IOException.class, () -> ServicesReadProbe.run(client));
            assertEquals(Arrays.asList("/services/v2/me"), paths);
        } finally { server.stop(0); }
    }
    @Test void malformedResponseDoesNotLeakPayloadInError() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            byte[] data = (e.getRequestURI().getPath().endsWith("/me") ? "{}" : "private content is not JSON").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            java.io.IOException error = assertThrows(java.io.IOException.class, () -> ServicesReadProbe.run(client));
            assertFalse(error.toString().contains("private"));
            assertNull(error.getCause());
        } finally { server.stop(0); }
    }

}
