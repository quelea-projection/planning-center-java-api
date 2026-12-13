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
import org.quelea.planningcenter.model.services.Item;
import org.quelea.planningcenter.model.services.ItemTime;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.model.services.PlanTime;
import org.quelea.planningcenter.path.services.ItemTimePath;
import org.quelea.planningcenter.path.services.ItemTimesPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class ItemTimesTest {
    @Test void readsItemTimesAndLinkedPlanTime() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestMethod() + " " + e.getRequestURI());
            String item = "{\"type\":\"ItemTime\",\"id\":\"4\",\"attributes\":{\"exclude\":true,\"length\":120,\"length_offset\":5,\"live_start_at\":\"2026-01-01T12:00:00Z\"},\"relationships\":{\"plan_time\":{\"data\":{\"type\":\"PlanTime\",\"id\":\"8\"}}}}";
            byte[] data = ("{\"data\":" + (path.endsWith("/item_times/") ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            org.quelea.planningcenter.path.services.ItemPath parent = client.services().serviceType("1").plan("2").item("3");
            ItemTime value = parent.itemTimes().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertTrue(value.isExclude());
            assertEquals(120, value.getLength());
            assertEquals(5, value.getLengthOffset());
            assertEquals(Instant.parse("2026-01-01T12:00:00Z"), value.getLiveStartAt());
            assertEquals("8", value.getPlanTime().getId());
            assertEquals("4", parent.itemTime("4").api().get().execute().body().get().getId());
            assertEquals("GET /services/v2/service_types/1/plans/2/items/3/item_times/?per_page=10", requests.get(0));
            assertEquals("GET /services/v2/service_types/1/plans/2/items/3/item_times/4/", requests.get(1));
        } finally { server.stop(0); }
    }
}
