package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.path.services.*;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class TeamLeaderTest {
    @Test void readsLeadersAndRelatedPeopleAndTeam() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestURI().toString());
            boolean people = path.endsWith("/people/");
            boolean team = path.endsWith("/team/");
            boolean list = people || path.endsWith("/team_leaders/");
            String item = people ? "{\"type\":\"Person\",\"id\":\"4\",\"attributes\":{\"first_name\":\"Alex\"}}" : team ? "{\"type\":\"Team\",\"id\":\"5\",\"attributes\":{\"name\":\"Music\"}}" : "{\"type\":\"TeamLeader\",\"id\":\"3\",\"attributes\":{\"send_responses_for_accepts\":true,\"send_responses_for_blockouts\":false,\"send_responses_for_declines\":true}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            TeamLeader result = client.services().person("1").teamLeaders().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertEquals(Boolean.TRUE, result.getSendResponsesForAccepts());
            assertEquals(Boolean.FALSE, result.getSendResponsesForBlockouts());
            TeamLeaderPath path = client.services().person("1").teamLeader("3");
            assertEquals(Boolean.TRUE, path.api().get().execute().body().get().getSendResponsesForDeclines());
            assertEquals("Alex", path.people().api().get().execute().body().get().get(0).getFirstName());
            assertEquals("Music", path.team().api().get().execute().body().get().getName());
            assertEquals("3", client.services().team("5").teamLeaders().api().get().execute().body().get().get(0).getId());
            assertTrue(requests.get(0).endsWith("/people/1/team_leaders/?per_page=10"));
            assertTrue(requests.get(1).endsWith("/people/1/team_leaders/3/"));
            assertTrue(requests.get(2).endsWith("/people/1/team_leaders/3/people/"));
            assertTrue(requests.get(3).endsWith("/people/1/team_leaders/3/team/"));
            assertTrue(requests.get(4).endsWith("/teams/5/team_leaders/"));
        } finally { server.stop(0); }
    }
}
