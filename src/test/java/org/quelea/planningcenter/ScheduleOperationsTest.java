package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.path.services.SchedulePath;
import org.quelea.planningcenter.path.services.SchedulesPath;
import org.quelea.planningcenter.service.services.ScheduleResponse;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class ScheduleOperationsTest {
    @Test void readsSchedulesAndRespondsToRequests() throws Exception {
        List<String> paths = new ArrayList<>(); List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); paths.add(e.getRequestMethod() + " " + e.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buf = new byte[256]; int n;
            while ((n = e.getRequestBody().read(buf)) != -1) out.write(buf, 0, n);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("POST")) { byte[] data = "{\"result\":\"ok\"}".getBytes(StandardCharsets.UTF_8); e.sendResponseHeaders(201, data.length); e.getResponseBody().write(data); e.close(); return; }
            boolean times = path.endsWith("/plan_times/") || path.endsWith("/declined_plan_times/");
            boolean team = path.endsWith("/team/"); boolean list = times || (path.endsWith("/schedules/") || path.endsWith("/my_schedules/"));
            String type = times ? "PlanTime" : team ? "Team" : "Schedule";
            String item = "{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":{\"status\":\"U\",\"can_rehearse\":true,\"reschedule_declines\":\"volunteer\"}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule()).configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            SchedulesPath collection = client.services().person("1").schedules(); SchedulePath item = client.services().person("1").schedule("3");
            assertEquals("U", collection.api().get(Collections.singletonMap("filter", "future")).execute().body().get().get(0).getStatus());
            assertEquals(Boolean.TRUE, item.api().get().execute().body().get().getCanRehearse());
            assertEquals("3", item.planTimes().api().get().execute().body().get().get(0).getId());
            assertEquals("3", item.declinedPlanTimes().api().get().execute().body().get().get(0).getId());
            assertEquals("3", item.team().api().get().execute().body().get().getId());
            assertTrue(item.api().accept(ScheduleResponse.acceptAll()).execute().isSuccessful());
            assertTrue(item.api().accept(ScheduleResponse.acceptPartial("Away", Arrays.asList("5", "6"), "123", true)).execute().isSuccessful());
            assertTrue(item.api().decline(ScheduleResponse.decline("Away", "123", false)).execute().isSuccessful());
            assertEquals("GET /services/v2/people/1/schedules/?filter=future", paths.get(0));
            assertEquals("POST /services/v2/people/1/schedules/3/accept", paths.get(6));
            assertEquals("POST /services/v2/people/1/schedules/3/decline", paths.get(7));
            assertEquals(mapper.createObjectNode(), mapper.readTree(bodies.get(5)));
            JsonNode partial = mapper.readTree(bodies.get(6));
            assertEquals("ScheduleAccept", partial.at("/data/type").asText());
            assertEquals("5", partial.at("/data/relationships/declined_plan_times/data/0/id").asText());
            assertEquals("6", partial.at("/data/relationships/declined_plan_times/data/1/id").asText());
            assertEquals("123", partial.at("/data/attributes/replacement_id").asText());
            assertTrue(partial.at("/data/attributes/replacement_confirmed").asBoolean());
            JsonNode decline = mapper.readTree(bodies.get(7));
            assertEquals("ScheduleDecline", decline.at("/data/type").asText());
            assertTrue(decline.at("/data/relationships").isNull());
            assertFalse(decline.at("/data/attributes/replacement_confirmed").asBoolean());
            assertEquals("U", client.services().serviceType("2").plan("4").mySchedules().api().get().execute().body().get().get(0).getStatus());
            assertEquals("GET /services/v2/service_types/2/plans/4/my_schedules/", paths.get(8));
            assertThrows(NullPointerException.class, () -> ScheduleResponse.decline(null, null, null));
            assertThrows(NullPointerException.class, () -> ScheduleResponse.acceptPartial("", Arrays.asList("1", null), null, null));
        } finally {server.stop(0);}
    }
}
