package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.path.services.PlanTimePath;
import org.quelea.planningcenter.service.services.PersonWrite;
import org.quelea.planningcenter.service.services.PlanTimeWrite;
import org.quelea.planningcenter.service.services.PlanWrite;
import static org.junit.jupiter.api.Assertions.*;

class NestedPersonScheduleResourcesTest {
    @Test void readsUpdatesAndDeletesPlanTimesAndReadsNestedResources() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestMethod() + " " + path);
            if (e.getRequestMethod().equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            String type = path.contains("/declined_plan_times/") || path.contains("/plan_times/") ? "PlanTime" : path.contains("/person/") ? "Person" : path.contains("/team/") ? "Team" : "Plan";
            byte[] data = ("{\"data\":{\"type\":\"" + type + "\",\"id\":\"4\",\"attributes\":{}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            org.quelea.planningcenter.path.services.PlanPersonPath pp = c.services().person("1").planPerson("2");
            org.quelea.planningcenter.path.services.SchedulePath schedule = c.services().person("1").schedule("3");
            List<PlanTimePath> times = Arrays.asList(pp.planTime("4"), pp.declinedPlanTime("4"), schedule.planTime("4"), schedule.declinedPlanTime("4"));
            for (PlanTimePath time : times) {
                assertEquals("4", time.api().get().execute().body().get().getId());
                assertTrue(time.api().update(PlanTimeWrite.document("4", new ObjectMapper().createObjectNode().put("name", "Service"))).execute().isSuccessful());
                assertTrue(time.api().delete().execute().isSuccessful());
            }
            assertEquals("4", pp.person("4").api().get().execute().body().get().getId());
            assertTrue(pp.person("4").api().update(PersonWrite.document("4", new ObjectMapper().createObjectNode().put("preferred_app", "services"))).execute().isSuccessful());
            assertEquals("4", pp.plan("4").api().get().execute().body().get().getId());
            assertTrue(pp.plan("4").api().update(PlanWrite.document("4", new ObjectMapper().createObjectNode().put("title", "Sunday"))).execute().isSuccessful());
            assertTrue(pp.plan("4").api().delete().execute().isSuccessful());
            assertEquals("4", pp.team("4").api().get().execute().body().get().getId());
            assertEquals("4", schedule.team("4").api().get().execute().body().get().getId());
            String[] bases = {"/services/v2/people/1/plan_people/2/plan_times/4/", "/services/v2/people/1/plan_people/2/declined_plan_times/4/", "/services/v2/people/1/schedules/3/plan_times/4/", "/services/v2/people/1/schedules/3/declined_plan_times/4/"};
            for (int i = 0; i < bases.length; i++) {
                assertEquals("GET " + bases[i], requests.get(3 * i));
                assertEquals("PATCH " + bases[i], requests.get(3 * i + 1));
                assertEquals("DELETE " + bases[i], requests.get(3 * i + 2));
            }
            assertEquals("GET /services/v2/people/1/plan_people/2/person/4/", requests.get(12));
            assertEquals("PATCH /services/v2/people/1/plan_people/2/person/4/", requests.get(13));
            assertEquals("GET /services/v2/people/1/plan_people/2/plan/4/", requests.get(14));
            assertEquals("PATCH /services/v2/people/1/plan_people/2/plan/4/", requests.get(15));
            assertEquals("DELETE /services/v2/people/1/plan_people/2/plan/4/", requests.get(16));
            assertEquals("GET /services/v2/people/1/plan_people/2/team/4/", requests.get(17));
            assertEquals("GET /services/v2/people/1/schedules/3/team/4/", requests.get(18));
        } finally { server.stop(0); }
    }
}
