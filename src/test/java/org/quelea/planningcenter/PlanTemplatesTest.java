package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class PlanTemplatesTest {
    @Test void readsTemplatesAndBuildsAssociationPaths() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            String resource = "{\"type\":\"PlanTemplate\",\"id\":\"7\",\"attributes\":{\"name\":\"Sunday\",\"item_count\":3}}";
            String body = "{\"data\":" + (path.endsWith("/7/") ? resource : "[" + resource + "]") + "}";
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8); exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Sunday", client.services().serviceType("1").planTemplates().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getName());
            assertEquals(3, client.services().serviceType("1").planTemplate("7").api().get().execute().body().get().getItemCount());
            assertTrue(client.services().serviceType("1").planTemplate("7").items().api().get().request().url().encodedPath().endsWith("/plan_templates/7/items/"));
            assertTrue(client.services().serviceType("1").planTemplate("7").notes().api().get().request().url().encodedPath().endsWith("/plan_templates/7/notes/"));
            assertTrue(client.services().serviceType("1").planTemplate("7").teamMembers().api().get().request().url().encodedPath().endsWith("/plan_templates/7/team_members/"));
        } finally { server.stop(0); }
    }
}
