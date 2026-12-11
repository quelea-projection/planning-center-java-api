package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PersonTeamPositionAssignmentWrite;
import static org.junit.jupiter.api.Assertions.*;
class PersonTeamPositionAssignmentTest {
    @Test void readsWritesAndTraversesAssignments() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(); byte[] buf = new byte[256]; int n;
            while ((n = e.getRequestBody().read(buf)) != -1) out.write(buf, 0, n);
            String path = e.getRequestURI().getPath(); requests.add(e.getRequestMethod() + " " + path + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            boolean list = path.endsWith("/person_team_position_assignments/") && e.getRequestMethod().equals("GET");
            String item = path.endsWith("/person/") ? "{\"type\":\"Person\",\"id\":\"4\",\"attributes\":{\"first_name\":\"Alex\"}}" : path.endsWith("/team_position/") ? "{\"type\":\"TeamPosition\",\"id\":\"2\",\"attributes\":{\"name\":\"Keys\"}}" : "{\"type\":\"PersonTeamPositionAssignment\",\"id\":\"3\",\"attributes\":{\"schedule_preference\":\"Choose Weeks\",\"preferred_weeks\":[\"1\",\"3\"]}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            org.quelea.planningcenter.path.services.TeamPositionPath position = c.services().serviceType("1").teamPosition("2");
            assertEquals("3", position.positionAssignments().api().get().execute().body().get().get(0).getPreferredWeeks().get(1));
            com.fasterxml.jackson.databind.node.ObjectNode attributes = new ObjectMapper().createObjectNode().put("person_id", "4").put("schedule_preference", "Choose Weeks");
            assertTrue(position.positionAssignments().api().create(PersonTeamPositionAssignmentWrite.document(null, attributes)).execute().isSuccessful());
            org.quelea.planningcenter.path.services.PersonTeamPositionAssignmentPath assignment = position.positionAssignment("3");
            assertEquals("Choose Weeks", assignment.api().get().execute().body().get().getSchedulePreference());
            assertTrue(assignment.api().update(PersonTeamPositionAssignmentWrite.document("3", attributes)).execute().isSuccessful());
            assertEquals("Alex", assignment.person().api().get().execute().body().get().getFirstName());
            assertEquals("Keys", assignment.teamPosition().api().get().execute().body().get().getName());
            assertTrue(assignment.api().delete().execute().isSuccessful());
            assertTrue(c.services().person("4").positionAssignments().api().get().execute().isSuccessful());
            assertTrue(c.services().team("5").positionAssignments().api().get().execute().isSuccessful());
            assertTrue(requests.get(1).contains("\"type\":\"PersonTeamPositionAssignment\""));
            assertTrue(requests.get(1).contains("\"person_id\":\"4\""));
            assertTrue(requests.get(3).startsWith("PATCH /services/v2/service_types/1/team_positions/2/person_team_position_assignments/3/"));
            assertTrue(requests.get(6).startsWith("DELETE /services/v2/service_types/1/team_positions/2/person_team_position_assignments/3/"));
            assertTrue(requests.get(7).startsWith("GET /services/v2/people/4/person_team_position_assignments/"));
            assertTrue(requests.get(8).startsWith("GET /services/v2/teams/5/person_team_position_assignments/"));
        } finally { server.stop(0); }
    }
}
