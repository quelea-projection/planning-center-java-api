package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TeamPositionTest {
    @Test void readsPositionsAndRelatedResources() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            paths.add(exchange.getRequestURI().toString());
            boolean tags = path.endsWith("/tags/");
            boolean team = path.endsWith("/team/");
            boolean list = tags || path.endsWith("/team_positions/");
            String item = tags ? "{\"type\":\"Tag\",\"id\":\"4\",\"attributes\":{\"name\":\"Piano\"}}" : team ? "{\"type\":\"Team\",\"id\":\"5\",\"attributes\":{\"name\":\"Music\"}}" : "{\"type\":\"TeamPosition\",\"id\":\"3\",\"attributes\":{\"name\":\"Keys\",\"sequence\":2,\"tags\":[\"4\"],\"tag_groups\":[],\"negative_tag_groups\":[]},\"relationships\":{\"tags\":{\"data\":[{\"type\":\"Tag\",\"id\":\"4\"}]}}}";
            byte[] body = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Keys", c.services().serviceType("1").teamPositions().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getName());
            assertEquals("4", c.services().serviceType("1").teamPosition("3").api().get().execute().body().get().getTags().get(0).asText());
            assertEquals("Piano", c.services().serviceType("1").teamPosition("3").tags().api().get().execute().body().get().get(0).getName());
            assertEquals("Music", c.services().serviceType("1").teamPosition("3").team().api().get().execute().body().get().getName());
            assertEquals("Keys", c.services().team("5").positions().api().get().execute().body().get().get(0).getName());
            assertTrue(paths.get(0).endsWith("/service_types/1/team_positions/?per_page=10"));
            assertTrue(paths.get(1).endsWith("/service_types/1/team_positions/3/"));
            assertTrue(paths.get(2).endsWith("/service_types/1/team_positions/3/tags/"));
            assertTrue(paths.get(3).endsWith("/service_types/1/team_positions/3/team/"));
            assertTrue(paths.get(4).endsWith("/teams/5/team_positions/"));
        } finally { server.stop(0); }
    }
}
