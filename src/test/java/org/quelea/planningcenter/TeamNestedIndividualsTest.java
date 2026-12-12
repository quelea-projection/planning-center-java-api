package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.path.services.PersonTeamPositionAssignmentPath;
import org.quelea.planningcenter.path.services.TeamLeaderPath;
import org.quelea.planningcenter.service.services.PersonWrite;
import static org.junit.jupiter.api.Assertions.*;

class TeamNestedIndividualsTest {
    @Test void readsAndUpdatesDocumentedNestedResources() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestMethod() + " " + e.getRequestURI());
            String type = path.contains("/team_position/") ? "TeamPosition"
                    : path.contains("/people/4/") || path.contains("/person/4/") ? "Person"
                    : path.contains("/team/5/") ? "Team" : "TeamLeader";
            byte[] data = ("{\"data\":{\"type\":\"" + type + "\",\"id\":\"4\",\"attributes\":{}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            TeamLeaderPath leader = c.services().person("1").teamLeader("3");
            assertEquals("4", leader.person("4").api().get().execute().body().get().getId());
            assertTrue(leader.person("4").api().update(PersonWrite.document("4", new ObjectMapper().createObjectNode().put("preferred_app", "services"))).execute().isSuccessful());
            assertEquals("4", leader.team("5").api().get().execute().body().get().getId());
            assertEquals("4", c.services().team("5").teamLeader("3").api().get().execute().body().get().getId());
            PersonTeamPositionAssignmentPath assignment = c.services().serviceType("1").teamPosition("2").positionAssignment("3");
            assertEquals("4", assignment.person("4").api().get().execute().body().get().getId());
            assertTrue(assignment.person("4").api().update(PersonWrite.document("4", new ObjectMapper().createObjectNode().put("preferred_app", "services"))).execute().isSuccessful());
            assertEquals("4", assignment.teamPosition("5").api().get().execute().body().get().getId());
            assertEquals("GET /services/v2/people/1/team_leaders/3/people/4/", requests.get(0));
            assertEquals("PATCH /services/v2/people/1/team_leaders/3/people/4/", requests.get(1));
            assertEquals("GET /services/v2/people/1/team_leaders/3/team/5/", requests.get(2));
            assertEquals("GET /services/v2/teams/5/team_leaders/3/", requests.get(3));
            assertEquals("GET /services/v2/service_types/1/team_positions/2/person_team_position_assignments/3/person/4/", requests.get(4));
            assertEquals("PATCH /services/v2/service_types/1/team_positions/2/person_team_position_assignments/3/person/4/", requests.get(5));
            assertEquals("GET /services/v2/service_types/1/team_positions/2/person_team_position_assignments/3/team_position/5/", requests.get(6));
        } finally { server.stop(0); }
    }
}
