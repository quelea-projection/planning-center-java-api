package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;
class TeamsTest {
    @Test void readsAndCreatesTeamsAndArchives() throws Exception {
        java.util.List<String> paths = new java.util.ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); paths.add(e.getRequestMethod() + " " + path);
            if (path.endsWith("/archive") || path.endsWith("/unarchive")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            String item = "{\"type\":\"Team\",\"id\":\"3\",\"attributes\":{\"name\":\"Music\"}}";
            boolean list = e.getRequestMethod().equals("GET") && path.endsWith("/teams/");
            byte[] body = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, body.length); e.getResponseBody().write(body); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Music", c.services().teams().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getName());
            assertEquals("3", c.services().team("3").api().get().execute().body().get().getId());
            org.quelea.planningcenter.http.ApiRequestBody body = org.quelea.planningcenter.http.ApiRequestBody.create("{\"data\":{\"type\":\"Team\",\"attributes\":{\"name\":\"Music\"}}}", org.quelea.planningcenter.http.ApiMediaType.get("application/vnd.api+json"));
            assertTrue(c.services().serviceType("1").teams().api().create(body).execute().isSuccessful());
            assertTrue(c.services().team("3").api().archive().execute().isSuccessful());
            assertTrue(c.services().team("3").api().unarchive().execute().isSuccessful());
            assertEquals("POST /services/v2/service_types/1/teams/", paths.get(2));
            assertEquals("POST /services/v2/teams/3/unarchive", paths.get(4));
        } finally { server.stop(0); }
    }
}
