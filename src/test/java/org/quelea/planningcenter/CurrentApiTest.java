package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class CurrentApiTest {
    @Test void readsCurrentResourcesWithSeparateTypeRegistry() throws Exception {
        AtomicReference<String> requested = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath(); requested.set(exchange.getRequestURI().toString());
            String item = path.endsWith("/organization") || path.endsWith("/v2/")
                ? "{\"type\":\"Organization\",\"id\":\"7\",\"attributes\":{\"name\":\"Church\",\"time_zone\":\"Europe/London\"}}"
                : "{\"type\":\"Person\",\"id\":\"8\",\"attributes\":{\"first_name\":\"Alex\",\"email\":\"a@example.test\"}}";
            String data = path.endsWith("/people") ? "[" + item + "]" : item;
            byte[] body = ("{\"data\":" + data + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Church", client.current().organization().execute().body().get().getName());
            assertEquals("Alex", client.current().me().execute().body().get().getFirstName());
            assertEquals("a@example.test", client.current().people(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getEmail());
            assertTrue(requested.get().contains("/current/v2/people?per_page=10"));
            assertEquals("8", client.current().person("8").execute().body().get().getId());
            assertEquals("Europe/London", client.current().personOrganization("8").execute().body().get().getTimeZone());
            assertTrue(requested.get().endsWith("/current/v2/people/8/organization"));
        } finally { server.stop(0); }
    }
}
