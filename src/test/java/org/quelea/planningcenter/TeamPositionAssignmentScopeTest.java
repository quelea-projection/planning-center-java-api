package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PersonTeamPositionAssignmentWrite;
import static org.junit.jupiter.api.Assertions.*;

class TeamPositionAssignmentScopeTest {
    @Test void readsPositionsAndReadsWritesAssignmentsInDocumentedScopes() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<String> requests = new ArrayList<>();
        List<JsonNode> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestMethod() + " " + e.getRequestURI());
            if (e.getRequestMethod().equals("PATCH") || e.getRequestMethod().equals("POST")) bodies.add(mapper.readTree(e.getRequestBody()));
            if (e.getRequestMethod().equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            boolean assignment = path.contains("person_team_position_assignments");
            boolean list = assignment && path.endsWith("/person_team_position_assignments/") && e.getRequestMethod().equals("GET");
            String item = assignment ? "{\"type\":\"PersonTeamPositionAssignment\",\"id\":\"4\",\"attributes\":{\"schedule_preference\":\"Every week\"}}" : "{\"type\":\"TeamPosition\",\"id\":\"3\",\"attributes\":{\"name\":\"Keys\"}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Keys", c.services().serviceType("1").teamPosition("3").api().get(Collections.singletonMap("include", "team")).execute().body().get().getName());
            assertEquals("Keys", c.services().team("5").positions().api().get("3", Collections.singletonMap("fields[TeamPosition]", "name")).execute().body().get().getName());
            ObjectNode attributes = mapper.createObjectNode().put("schedule_preference", "Every week");
            ObjectNode relationships = mapper.createObjectNode();
            ObjectNode person = relationships.putObject("person").putObject("data"); person.put("type", "Person"); person.put("id", "2");
            assertTrue(c.services().serviceType("1").teamPosition("3").positionAssignments().api().create(PersonTeamPositionAssignmentWrite.document(null, attributes, relationships), Collections.singletonMap("include", "person")).execute().isSuccessful());
            assertEquals("Every week", c.services().serviceType("1").teamPosition("3").positionAssignments().api().getByTimePreferences(Arrays.asList("1", "none"), Collections.singletonMap("filter", "time_preference_options")).execute().body().get().get(0).getSchedulePreference());
            assertEquals("4", c.services().person("2").positionAssignments().api().get("4", Collections.singletonMap("include", "team_position")).execute().body().get().getId());
            assertTrue(c.services().person("2").positionAssignments().api().update("4", PersonTeamPositionAssignmentWrite.document("4", attributes), Collections.singletonMap("include", "person")).execute().isSuccessful());
            assertTrue(c.services().person("2").positionAssignments().api().delete("4").execute().isSuccessful());
            assertEquals("4", c.services().team("5").positionAssignments().api().get("4").execute().body().get().getId());
            assertTrue(c.services().team("5").positionAssignments().api().update("4", PersonTeamPositionAssignmentWrite.document("4", attributes), Collections.singletonMap("fields[PersonTeamPositionAssignment]", "schedule_preference")).execute().isSuccessful());
            assertTrue(c.services().team("5").positionAssignments().api().delete("4").execute().isSuccessful());
            assertEquals("GET /services/v2/service_types/1/team_positions/3/?include=team", requests.get(0));
            assertEquals("GET /services/v2/teams/5/team_positions/3/?fields%5BTeamPosition%5D=name", requests.get(1));
            assertEquals("POST /services/v2/service_types/1/team_positions/3/person_team_position_assignments/?include=person", requests.get(2));
            assertEquals("GET /services/v2/service_types/1/team_positions/3/person_team_position_assignments/?time_preference_option_ids%5B%5D=1&time_preference_option_ids%5B%5D=none&filter=time_preference_options", requests.get(3));
            assertEquals("GET /services/v2/people/2/person_team_position_assignments/4/?include=team_position", requests.get(4));
            assertEquals("PATCH /services/v2/people/2/person_team_position_assignments/4/?include=person", requests.get(5));
            assertEquals("DELETE /services/v2/people/2/person_team_position_assignments/4/", requests.get(6));
            assertEquals("GET /services/v2/teams/5/person_team_position_assignments/4/", requests.get(7));
            assertEquals("PATCH /services/v2/teams/5/person_team_position_assignments/4/?fields%5BPersonTeamPositionAssignment%5D=schedule_preference", requests.get(8));
            assertEquals("DELETE /services/v2/teams/5/person_team_position_assignments/4/", requests.get(9));
            assertEquals("Person", bodies.get(0).at("/data/relationships/person/data/type").asText());
            assertEquals("2", bodies.get(0).at("/data/relationships/person/data/id").asText());
        } finally { server.stop(0); }
    }
}
