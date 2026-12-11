package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.PlanTime;
import org.quelea.planningcenter.service.services.PlanTimeWrite;
import static org.junit.jupiter.api.Assertions.*;

class PlanTimeContractTest {
    @Test void readsFieldsAndRelationshipsAndWritesReminderMaps() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buf = new byte[256]; int n;
            while ((n = exchange.getRequestBody().read(buf)) != -1) out.write(buf, 0, n);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) {exchange.sendResponseHeaders(204, -1); exchange.close(); return;}
            boolean list = path.endsWith("/plan_times/") && exchange.getRequestMethod().equals("GET");
            String reminders = list ? "{\"42\":3,\"43\":0}" : "[{\"team_id\":42,\"value\":3}]";
            String item = "{\"type\":\"PlanTime\",\"id\":\"3\",\"attributes\":{\"name\":\"Sunday\",\"team_reminders\":" + reminders + ",\"scheduled_team_ids\":[42,\"43\"],\"special_service_time\":true},\"relationships\":{\"assigned_positions\":{\"data\":[{\"type\":\"TeamPosition\",\"id\":\"9\"}]}}}";
            byte[] data = ("{\"data\":"+(list ? "["+item+"]" : item)+"}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200,data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            PlanTime time = c.services().serviceType("1").planTimes().api().get(Collections.singletonMap("where[time_type]", "service")).execute().body().get().get(0);
            assertEquals(Arrays.asList("42", "43"), time.getScheduledTeamIds());
            assertEquals(Boolean.TRUE, time.getSpecialServiceTime());
            assertEquals("9", time.getAssignedPositions().get(0).getId());
            assertEquals(42, time.getTeamReminders().get(0).getTeamId());
            assertEquals(3, time.getTeamReminders().get(0).getValue());
            assertEquals(43, time.getTeamReminders().get(1).getTeamId());
            assertEquals(0, time.getTeamReminders().get(1).getValue());
            PlanTime single = c.services().serviceType("1").planTime("3").api().get(Collections.singletonMap("fields[PlanTime]", "team_reminders")).execute().body().get();
            assertEquals(42, single.getTeamReminders().get(0).getTeamId());
            assertEquals(3, single.getTeamReminders().get(0).getValue());
            ObjectMapper mapper = new ObjectMapper();
            ObjectNode attrs = mapper.createObjectNode(); attrs.putObject("team_reminders").put("42", 3);
            assertTrue(c.services().serviceType("1").plan("2").planTimes().api().create(PlanTimeWrite.document(null, attrs)).execute().isSuccessful());
            assertTrue(c.services().serviceType("1").planTime("3").api().update(PlanTimeWrite.document("3", attrs)).execute().isSuccessful());
            assertTrue(c.services().serviceType("1").planTime("3").api().delete().execute().isSuccessful());
            assertEquals("GET /services/v2/service_types/1/plan_times/?where%5Btime_type%5D=service", requests.get(0));
            assertEquals("GET /services/v2/service_types/1/plan_times/3/?fields%5BPlanTime%5D=team_reminders", requests.get(1));
            assertEquals("POST /services/v2/service_types/1/plans/2/plan_times/", requests.get(2));
            assertEquals(3, mapper.readTree(bodies.get(2)).at("/data/attributes/team_reminders/42").asInt());
            assertEquals("PATCH /services/v2/service_types/1/plan_times/3/", requests.get(3));
            assertEquals("DELETE /services/v2/service_types/1/plan_times/3/", requests.get(4));
        } finally {server.stop(0);}
    }
}
