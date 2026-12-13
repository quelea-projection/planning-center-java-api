package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.path.services.LivePath;
import org.quelea.planningcenter.path.services.LivesPath;
import org.quelea.planningcenter.service.services.LiveWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class LiveTest {
    @Test void accessesLiveResourcesActionsAndAssociations() throws Exception {
        List<String> paths = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); paths.add(e.getRequestMethod() + " " + e.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int n;
            while ((n = e.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, n);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE") || path.endsWith("/go_to_next_item") || path.endsWith("/go_to_previous_item") || path.endsWith("/toggle_control")) {
                e.sendResponseHeaders(204, -1); e.close(); return;
            }
            String type = path.endsWith("/controller/") ? "Person" : path.endsWith("/current_item_time/") || path.endsWith("/next_item_time/") ? "ItemTime" : path.endsWith("/items/") ? "Item" : path.endsWith("/service_type/") ? "ServiceType" : path.endsWith("/watchable_plans/") ? "Plan" : "Live";
            boolean list = e.getRequestMethod().equals("GET") && (path.endsWith("/live/") || path.endsWith("/items/") || path.endsWith("/watchable_plans/"));
            String attributes = type.equals("Live") ? "{\"title\":\"Morning\",\"can_control\":true}" : "{}";
            String item = "{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":" + attributes + "}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            LivesPath collection = client.services().serviceType("1").plan("2").live();
            LivePath live = client.services().series("4").plan("2").live("3");
            assertEquals("Morning", collection.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getTitle());
            assertEquals(Boolean.TRUE, live.api().get().execute().body().get().getCanControl());
            assertTrue(live.api().update(LiveWrite.document("3", new ObjectMapper().createObjectNode())).execute().isSuccessful());
            assertTrue(live.api().goToNextItem().execute().isSuccessful());
            assertTrue(live.api().goToPreviousItem().execute().isSuccessful());
            assertTrue(live.api().toggleControl().execute().isSuccessful());
            assertEquals("3", live.controller().api().get().execute().body().get().getId());
            assertEquals("3", live.currentItemTime().api().get().execute().body().get().getId());
            assertEquals("3", live.nextItemTime().api().get().execute().body().get().getId());
            assertEquals("3", live.items().api().get().execute().body().get().get(0).getId());
            assertEquals("3", live.serviceType().api().get().execute().body().get().getId());
            assertEquals("3", live.watchablePlans().api().get().execute().body().get().get(0).getId());
            assertTrue(live.api().delete().execute().isSuccessful());
            LivesPath seriesCollection = client.services().series("4").plan("2").live();
            assertEquals("Morning", seriesCollection.api().create(LiveWrite.document(null, new ObjectMapper().createObjectNode())).execute().body().get().getTitle());
            assertEquals("GET /services/v2/service_types/1/plans/2/live/?per_page=10", paths.get(0));
            assertEquals("POST /services/v2/series/4/plans/2/live/3/go_to_next_item", paths.get(3));
            assertEquals("POST /services/v2/series/4/plans/2/live/3/go_to_previous_item", paths.get(4));
            assertEquals("POST /services/v2/series/4/plans/2/live/3/toggle_control", paths.get(5));
            assertEquals("Live", new ObjectMapper().readTree(bodies.get(2)).at("/data/type").asText());
            assertEquals("POST /services/v2/series/4/plans/2/live/", paths.get(13));
        } finally { server.stop(0); }
    }
}
