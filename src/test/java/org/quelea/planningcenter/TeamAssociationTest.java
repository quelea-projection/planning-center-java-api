package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PersonWrite;
import org.quelea.planningcenter.service.services.PersonTeamPositionAssignmentWrite;
import org.quelea.planningcenter.service.services.ServiceTypeWrite;
import static org.junit.jupiter.api.Assertions.*;

class TeamAssociationTest {
    @Test void accessesTeamPeopleServiceTypesAndPositionAssignments() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); requests.add(e.getRequestMethod() + " " + path);
            if (e.getRequestMethod().equals("DELETE")) {e.sendResponseHeaders(204, -1);e.close();return;}
            String type = path.contains("/person_team_position_assignments/") ? "PersonTeamPositionAssignment" : path.contains("/service_types/") ? "ServiceType" : "Person";
            boolean list = e.getRequestMethod().equals("GET") && (path.endsWith("/people/") || path.endsWith("/service_types/") || path.endsWith("/person_team_position_assignments/"));
            String item = "{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":{}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data);e.close();
        });server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            org.quelea.planningcenter.path.services.TeamPath team = c.services().team("1");
            ObjectMapper mapper = new ObjectMapper();
            assertEquals("3", team.people().api().get().execute().body().get().get(0).getId());
            assertEquals("3", team.person("3").api().get().execute().body().get().getId());
            assertTrue(team.person("3").api().update(PersonWrite.document("3", mapper.createObjectNode().put("preferred_app", "services"))).execute().isSuccessful());
            assertEquals("3", team.serviceTypes().api().get().execute().body().get().get(0).getId());
            assertEquals("3", team.serviceType("3").api().get().execute().body().get().getId());
            assertTrue(team.serviceType("3").api().update(ServiceTypeWrite.document("3", mapper.createObjectNode().put("name", "Sunday"))).execute().isSuccessful());
            assertTrue(team.serviceType("3").api().delete().execute().isSuccessful());
            assertEquals("3", team.positionAssignments().api().get().execute().body().get().get(0).getId());
            assertEquals("3", team.positionAssignment("3").api().get().execute().body().get().getId());
            assertTrue(team.positionAssignment("3").api().update(PersonTeamPositionAssignmentWrite.document("3", mapper.createObjectNode().put("schedule_preference", "Every week"))).execute().isSuccessful());
            assertTrue(team.positionAssignment("3").api().delete().execute().isSuccessful());
            assertEquals("GET /services/v2/teams/1/people/", requests.get(0));
            assertEquals("PATCH /services/v2/teams/1/people/3/", requests.get(2));
            assertEquals("GET /services/v2/teams/1/service_types/", requests.get(3));
            assertEquals("PATCH /services/v2/teams/1/service_types/3/", requests.get(5));
            assertEquals("DELETE /services/v2/teams/1/service_types/3/", requests.get(6));
            assertEquals("GET /services/v2/teams/1/person_team_position_assignments/", requests.get(7));
            assertEquals("GET /services/v2/teams/1/person_team_position_assignments/3/", requests.get(8));
            assertEquals("PATCH /services/v2/teams/1/person_team_position_assignments/3/", requests.get(9));
            assertEquals("DELETE /services/v2/teams/1/person_team_position_assignments/3/", requests.get(10));
        } finally {server.stop(0);}
    }
}
