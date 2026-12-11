package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class WebhooksApiTest {
    @Test void readsOrganizationAndAvailableEvents() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            request.set(exchange.getRequestURI().toString());
            String data = exchange.getRequestURI().getPath().contains("available_events")
                ? "[{\"type\":\"AvailableEvent\",\"id\":\"1\",\"attributes\":{\"name\":\"people.v2.events.person.updated\",\"action\":\"updated\"}}]"
                : "{\"type\":\"Organization\",\"id\":\"7\",\"attributes\":{}}";
            byte[] bytes = ("{\"data\":" + data + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("7", client.webhooks().organization().execute().body().get().getId());
            assertEquals("updated", client.webhooks().availableEvents(Collections.singletonMap("per_page", "20")).execute().body().get().get(0).getAction());
            assertEquals("/webhooks/v2/available_events?per_page=20", request.get());
        } finally { server.stop(0); }
    }
}
