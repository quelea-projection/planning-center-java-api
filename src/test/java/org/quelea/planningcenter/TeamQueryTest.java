package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Team;
import static org.junit.jupiter.api.Assertions.*;

class TeamQueryTest {
    @Test void readsExpandedTeamAndFiltersCollections() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            paths.add(e.getRequestMethod() + " " + e.getRequestURI());
            if (e.getRequestMethod().equals("POST")) {e.sendResponseHeaders(204, -1); e.close(); return;}
            String path = e.getRequestURI().getPath();
            if (path.contains("/service_types/")) {
                String item = "{\"type\":\"ServiceType\",\"id\":\"7\",\"attributes\":{\"name\":\"Sunday\"}}";
                byte[] data = ("{\"data\":" + (path.endsWith("/service_types/") ? "["+item+"]" : item) + "}").getBytes(StandardCharsets.UTF_8);
                e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();return;
            }
            String team = "{\"type\":\"Team\",\"id\":\"3\",\"attributes\":{\"name\":\"Music\",\"can_autoschedule\":true,\"can_create_positions\":false,\"can_edit_members\":true,\"can_view_settings\":false,\"deleted_at\":\"2026-01-01T10:00:00Z\",\"direct_messages_enabled\":true,\"rehearsal_team\":true,\"secure_team\":false,\"stage_color\":\"blue\",\"stage_variant\":\"dark\",\"viewers_see\":2},\"relationships\":{\"service_types\":{\"data\":[{\"type\":\"ServiceType\",\"id\":\"7\"}]},\"default_responds_to\":{\"data\":{\"type\":\"Person\",\"id\":\"0\"}}}}";
            boolean list = e.getRequestURI().getPath().endsWith("/teams/");
            byte[] data = ("{\"data\":" + (list ? "[" + team + "]" : team) + ",\"included\":[{\"type\":\"ServiceType\",\"id\":\"7\",\"attributes\":{\"name\":\"Sunday\"}}]}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Map<String, String> query = new LinkedHashMap<>(); query.put("include", "service_types"); query.put("fields[Team]", "name,stage_color");
            Team t = c.services().team("3").api().get(query).execute().body().get();
            assertEquals(Boolean.TRUE, t.getCanAutoschedule());
            assertEquals(Boolean.FALSE, t.getCanCreatePositions());
            assertEquals(Boolean.TRUE, t.getCanEditMembers());
            assertEquals(Boolean.FALSE, t.getCanViewSettings());
            assertEquals("2026-01-01T10:00:00Z", t.getDeletedAt().toString());
            assertEquals(Boolean.TRUE, t.getDirectMessagesEnabled());
            assertEquals(Boolean.TRUE, t.getRehearsalTeam());
            assertEquals(Boolean.FALSE, t.getSecureTeam());
            assertEquals("blue", t.getStageColor());
            assertEquals("dark", t.getStageVariant());
            assertEquals(Integer.valueOf(2), t.getViewersSee());
            assertEquals("Sunday", t.getServiceTypes().get(0).getName());
            assertEquals("0", t.getDefaultRespondsTo().getId());
            assertEquals("GET /services/v2/teams/3/?include=service_types&fields%5BTeam%5D=name%2Cstage_color", paths.get(0));
            query.clear(); query.put("where[name]", "Music"); query.put("filter", "editable"); query.put("per_page", "10");
            assertEquals("Music", c.services().teams().api().get(query).execute().body().get().get(0).getName());
            assertTrue(c.services().team("3").api().archive().execute().isSuccessful());
            assertTrue(c.services().team("3").api().unarchive().execute().isSuccessful());
            assertEquals("GET /services/v2/teams/?where%5Bname%5D=Music&filter=editable&per_page=10", paths.get(1));
            assertEquals("POST /services/v2/teams/3/archive", paths.get(2));
            assertEquals("POST /services/v2/teams/3/unarchive", paths.get(3));
            assertEquals("Sunday", c.services().team("3").serviceTypes().api().get().execute().body().get().get(0).getName());
            assertEquals("Sunday", c.services().team("3").serviceType("7").api().get().execute().body().get().getName());
            assertTrue(paths.get(4).startsWith("GET /services/v2/teams/3/service_types/"));
            assertEquals("GET /services/v2/teams/3/service_types/7/", paths.get(5));
        } finally {server.stop(0);}
    }
}
