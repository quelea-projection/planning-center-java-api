package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.SplitTeamRehearsalAssignment;
import org.quelea.planningcenter.path.services.SplitTeamRehearsalAssignmentPath;
import org.quelea.planningcenter.path.services.SplitTeamRehearsalAssignmentsPath;
import org.quelea.planningcenter.service.services.SplitTeamRehearsalAssignmentWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class SplitTeamRehearsalAssignmentTest {
    @Test void readsWritesAndTraversesTeam() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] b = new byte[256]; int n;
            while ((n = exchange.getRequestBody().read(b)) != -1) out.write(b, 0, n);
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI() + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            String assignment = path.endsWith("/team/") ? "{\"type\":\"Team\",\"id\":\"7\",\"attributes\":{\"name\":\"Music\"}}" : "{\"type\":\"SplitTeamRehearsalAssignment\",\"id\":\"4\",\"attributes\":{\"schedule_special_service_times\":true},\"relationships\":{\"team\":{\"data\":{\"type\":\"Team\",\"id\":\"7\"}}}}";
            boolean list = exchange.getRequestMethod().equals("GET") && path.endsWith("/split_team_rehearsal_assignments/");
            byte[] data = ("{\"data\":" + (list ? "[" + assignment + "]" : assignment) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            SplitTeamRehearsalAssignmentsPath list = client.services().serviceType("1").planTime("2").rehearsalAssignments();
            SplitTeamRehearsalAssignmentPath item = client.services().serviceType("1").planTime("2").rehearsalAssignment("4");
            assertTrue(list.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getScheduleSpecialServiceTimes());
            assertEquals("7", item.api().get().execute().body().get().getTeam().getId());
            assertEquals("Music", item.team().api().get().execute().body().get().getName());
            ObjectMapper mapper = new ObjectMapper();
            assertTrue(list.api().create(SplitTeamRehearsalAssignmentWrite.document(null, mapper.createObjectNode().put("schedule_special_service_times", true))).execute().isSuccessful());
            assertTrue(item.api().update(SplitTeamRehearsalAssignmentWrite.document("4", mapper.createObjectNode().put("schedule_special_service_times", false))).execute().isSuccessful());
            assertTrue(item.api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).contains("/plan_times/2/split_team_rehearsal_assignments/?per_page=10"));
            assertTrue(requests.get(2).startsWith("GET /services/v2/service_types/1/plan_times/2/split_team_rehearsal_assignments/4/team/"));
            assertEquals("SplitTeamRehearsalAssignment", mapper.readTree(requests.get(3).substring(requests.get(3).indexOf(" {" ) + 1)).at("/data/type").asText());
            assertTrue(requests.get(4).contains("\"schedule_special_service_times\":false"));
            assertTrue(requests.get(5).startsWith("DELETE /services/v2/service_types/1/plan_times/2/split_team_rehearsal_assignments/4/"));
        } finally { server.stop(0); }
    }
}
