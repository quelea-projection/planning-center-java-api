package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.LiveController;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.path.services.LiveControllerPath;
import org.quelea.planningcenter.path.services.LiveControllersPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class LiveControllerTest {
    @Test void readsServiceTypeControllersAndPersonLinkage() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(exchange.getRequestURI().toString());
            String item = "{\"type\":\"LiveController\",\"id\":\"3\",\"attributes\":{\"full_name\":\"Alex Smith\",\"created_at\":\"2026-01-01T10:00:00Z\"},\"relationships\":{\"person\":{\"data\":{\"type\":\"Person\",\"id\":\"4\"}}}}";
            boolean list = exchange.getRequestURI().getPath().endsWith("/live_controllers/");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            LiveController value = client.services().serviceType("1").liveControllers().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertEquals("Alex Smith", value.getFullName());
            assertEquals(Instant.parse("2026-01-01T10:00:00Z"), value.getCreatedAt());
            assertEquals("4", value.getPerson().getId());
            assertEquals("3", client.services().serviceType("1").liveController("3").api().get().execute().body().get().getId());
            assertEquals("/services/v2/service_types/1/live_controllers/?per_page=10", requests.get(0));
            assertEquals("/services/v2/service_types/1/live_controllers/3/", requests.get(1));
        } finally { server.stop(0); }
    }
}
