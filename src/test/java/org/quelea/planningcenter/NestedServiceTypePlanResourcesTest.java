package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.path.services.PlanPath;
import org.quelea.planningcenter.service.services.LiveWrite;
import org.quelea.planningcenter.service.services.PlanPersonWrite;
import org.quelea.planningcenter.service.services.PlanTimeWrite;
import org.quelea.planningcenter.service.services.PlanWrite;
import static org.junit.jupiter.api.Assertions.*;

class NestedServiceTypePlanResourcesTest {
    @Test void accessesNestedPlanResourcesListedInOpenApi() throws Exception {
        List<String> requests = new ArrayList<>(); List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); requests.add(e.getRequestMethod() + " " + path);
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = e.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE")) {e.sendResponseHeaders(204, -1);e.close();return;}
            String type = path.contains("/plan_times/") ? "PlanTime" : path.contains("/my_schedules/") ? "Schedule" : path.contains("/series/") ? "Series" : path.contains("/team_members/") ? "PlanPerson" : path.contains("/live/") ? "Live" : path.contains("/team/") ? "Team" : "Plan";
            boolean list = path.endsWith("/plan_times/") || path.endsWith("/team_members/");
            String item = "{\"type\":\"" + type + "\",\"id\":\"4\",\"attributes\":{}}";
            byte[] data = ("{\"data\":"+(list ? "["+item+"]" : item)+"}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            PlanPath plan = c.services().serviceType("1").plan("2"); ObjectMapper mapper = new ObjectMapper();
            assertEquals("4", plan.planTimes().api().get().execute().body().get().get(0).getId());
            assertEquals("4", plan.planTime("4").api().get().execute().body().get().getId());
            assertTrue(plan.planTime("4").api().update(PlanTimeWrite.document("4",mapper.createObjectNode().put("name","Sunday"))).execute().isSuccessful());
            assertTrue(plan.planTime("4").api().delete().execute().isSuccessful());
            PlanPath next = plan.nextPlan("4");
            assertEquals("4",next.api().get().execute().body().get().getId());
            assertTrue(next.api().update(PlanWrite.document("4",mapper.createObjectNode().put("title","Next"))).execute().isSuccessful());
            assertTrue(next.api().delete().execute().isSuccessful());
            PlanPath previous = plan.previousPlan("4");
            assertEquals("4",previous.api().get().execute().body().get().getId());
            assertTrue(previous.api().update(PlanWrite.document("4",mapper.createObjectNode().put("title","Previous"))).execute().isSuccessful());
            assertTrue(previous.api().delete().execute().isSuccessful());
            assertEquals("4",plan.mySchedule("4").api().get().execute().body().get().getId());
            assertEquals("4",plan.series("4").api().get().execute().body().get().getId());
            assertEquals("4",plan.teamMembers().api().get().execute().body().get().get(0).getId());
            assertTrue(plan.teamMember("4").api().update(PlanPersonWrite.document("4",mapper.createObjectNode().put("status","C"))).execute().isSuccessful());
            assertTrue(plan.teamMember("4").api().delete().execute().isSuccessful());
            assertEquals("4",plan.live("4").api().get().execute().body().get().getId());
            assertTrue(plan.live("4").api().update(LiveWrite.document("4",mapper.createObjectNode())).execute().isSuccessful());
            assertTrue(plan.live("4").api().delete().execute().isSuccessful());
            String base = "/services/v2/service_types/1/plans/2/";
            String[] expected = {"GET "+base+"plan_times/", "GET "+base+"plan_times/4/", "PATCH "+base+"plan_times/4/", "DELETE "+base+"plan_times/4/", "GET "+base+"next_plan/4/", "PATCH "+base+"next_plan/4/", "DELETE "+base+"next_plan/4/", "GET "+base+"previous_plan/4/", "PATCH "+base+"previous_plan/4/", "DELETE "+base+"previous_plan/4/", "GET "+base+"my_schedules/4/", "GET "+base+"series/4/", "GET "+base+"team_members/", "PATCH "+base+"team_members/4/", "DELETE "+base+"team_members/4/", "GET "+base+"live/4/", "PATCH "+base+"live/4/", "DELETE "+base+"live/4/"};
            assertEquals(java.util.Arrays.asList(expected),requests);
            assertEquals("Sunday",mapper.readTree(bodies.get(2)).at("/data/attributes/name").asText());
            assertEquals("Next",mapper.readTree(bodies.get(5)).at("/data/attributes/title").asText());
            assertEquals("C",mapper.readTree(bodies.get(13)).at("/data/attributes/status").asText());
        } finally {server.stop(0);}
    }
}
