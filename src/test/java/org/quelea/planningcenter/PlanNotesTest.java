package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class PlanNotesTest {
    @Test void readsNotesAndCategories() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            boolean category = exchange.getRequestURI().getPath().contains("plan_note_categories");
            String resource = category
                ? "{\"type\":\"PlanNoteCategory\",\"id\":\"2\",\"attributes\":{\"name\":\"Music\",\"sequence\":1}}"
                : "{\"type\":\"PlanNote\",\"id\":\"1\",\"attributes\":{\"content\":\"Start quietly\",\"category_name\":\"Music\"}}";
            byte[] body = ("{\"data\":[" + resource + "]}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Start quietly", client.services().serviceType("1").plan("2").notes().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getContent());
            assertEquals("Music", client.services().serviceType("1").planNoteCategories().api().get().execute().body().get().get(0).getName());
        } finally { server.stop(0); }
    }
}
