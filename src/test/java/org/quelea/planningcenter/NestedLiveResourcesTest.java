package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.path.services.LivePath;
import org.quelea.planningcenter.service.services.ItemWrite;
import org.quelea.planningcenter.service.services.PersonWrite;
import org.quelea.planningcenter.service.services.PlanWrite;
import org.quelea.planningcenter.service.services.ServiceTypeWrite;
import static org.junit.jupiter.api.Assertions.*;

class NestedLiveResourcesTest {
    @Test void readsAndWritesOpenApiListedNestedResources() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestMethod() + " " + path);
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] b = new byte[256]; int n;
            while ((n = e.getRequestBody().read(b)) != -1) out.write(b, 0, n);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            String type = path.contains("/controller/") ? "Person" : path.contains("/current_item_time/") || path.contains("/next_item_time/") ? "ItemTime" : path.contains("/items/") ? "Item" : path.contains("/service_type/") ? "ServiceType" : "Plan";
            byte[] data = ("{\"data\":{\"type\":\"" + type + "\",\"id\":\"4\",\"attributes\":{}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            LivePath live = c.services().series("1").plan("2").live("3");
            ObjectMapper mapper = new ObjectMapper();
            assertEquals("4", live.controller("4").api().get().execute().body().get().getId());
            assertTrue(live.controller("4").api().update(PersonWrite.document("4", mapper.createObjectNode().put("preferred_app", "services"))).execute().isSuccessful());
            assertEquals("4", live.currentItemTime("4").api().get().execute().body().get().getId());
            assertEquals("4", live.nextItemTime("4").api().get().execute().body().get().getId());
            assertEquals("4", live.item("4").api().get().execute().body().get().getId());
            assertTrue(live.item("4").api().update(ItemWrite.document("4", mapper.createObjectNode().put("title", "Welcome"))).execute().isSuccessful());
            assertTrue(live.item("4").api().delete().execute().isSuccessful());
            assertEquals("4", live.serviceType("4").api().get().execute().body().get().getId());
            assertTrue(live.serviceType("4").api().update(ServiceTypeWrite.document("4", mapper.createObjectNode().put("name", "Sunday"))).execute().isSuccessful());
            assertTrue(live.serviceType("4").api().delete().execute().isSuccessful());
            assertEquals("4", live.watchablePlan("4").api().get().execute().body().get().getId());
            assertTrue(live.watchablePlan("4").api().update(PlanWrite.document("4", mapper.createObjectNode().put("title", "Sunday"))).execute().isSuccessful());
            assertTrue(live.watchablePlan("4").api().delete().execute().isSuccessful());
            String base = "/services/v2/series/1/plans/2/live/3/";
            assertEquals("GET " + base + "controller/4/", requests.get(0));
            assertEquals("PATCH " + base + "controller/4/", requests.get(1));
            assertEquals("GET " + base + "current_item_time/4/", requests.get(2));
            assertEquals("GET " + base + "next_item_time/4/", requests.get(3));
            for (int i = 0; i < 3; i++) {
                String target = new String[]{"items/4/", "service_type/4/", "watchable_plans/4/"}[i];
                assertEquals("GET " + base + target, requests.get(4 + 3 * i));
                assertEquals("PATCH " + base + target, requests.get(5 + 3 * i));
                assertEquals("DELETE " + base + target, requests.get(6 + 3 * i));
                assertEquals("4", mapper.readTree(bodies.get(5 + 3 * i)).at("/data/id").asText());
            }
        } finally { server.stop(0); }
    }
}
