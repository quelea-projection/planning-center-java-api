package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PlanPersonWrite;
import static org.junit.jupiter.api.Assertions.*;
class PlanPersonOperationsTest {
    @Test void readsUpdatesDeletesAndCreatesPlanMembers() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(); byte[] b = new byte[256]; int n;
            while ((n = e.getRequestBody().read(b)) != -1) out.write(b, 0, n);
            String path = e.getRequestURI().getPath(); requests.add(e.getRequestMethod() + " " + e.getRequestURI() + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE")) {e.sendResponseHeaders(204,-1);e.close();return;}
            String type = path.endsWith("/person/") ? "Person" : path.endsWith("/plan/") ? "Plan" : path.endsWith("/team/") ? "Team" : path.endsWith("/plan_times/") || path.endsWith("/declined_plan_times/") ? "PlanTime" : "PlanPerson";
            boolean list = path.endsWith("/plan_people/") || type.equals("PlanTime");
            String item = "{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":{\"name\":\"Alex\",\"status\":\"C\"}}";
            byte[] data = ("{\"data\":"+(list ? "["+item+"]" : item)+"}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();
        });server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("C",c.services().person("1").planPeople().api().get(Collections.singletonMap("per_page","10")).execute().body().get().get(0).getStatus());
            org.quelea.planningcenter.path.services.PlanPersonPath pp = c.services().person("1").planPerson("3");
            assertEquals("Alex",pp.api().get().execute().body().get().getName());
            assertTrue(pp.api().update(PlanPersonWrite.document("3",new ObjectMapper().createObjectNode().put("status","C"))).execute().isSuccessful());
            assertNotNull(pp.person().api().get().execute().body().get());
            assertNotNull(pp.plan().api().get().execute().body().get());
            assertNotNull(pp.team().api().get().execute().body().get());
            assertEquals(1,pp.planTimes().api().get().execute().body().get().size());
            assertEquals(1,pp.declinedPlanTimes().api().get().execute().body().get().size());
            assertTrue(pp.api().delete().execute().isSuccessful());
            assertTrue(c.services().serviceType("2").plan("4").teamMembers().api().create(PlanPersonWrite.document(null,new ObjectMapper().createObjectNode().put("person_id","1"))).execute().isSuccessful());
            assertTrue(requests.get(0).contains("/people/1/plan_people/?per_page=10"));
            assertTrue(requests.get(2).contains("\"type\":\"PlanPerson\""));
            assertTrue(requests.get(8).startsWith("DELETE /services/v2/people/1/plan_people/3/"));
            assertTrue(requests.get(9).startsWith("POST /services/v2/service_types/2/plans/4/team_members/"));
        } finally {server.stop(0);}
    }
}
