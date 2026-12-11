package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArrangementSectionsTest {
    @Test void readsChordChartSectionsAndIndividualResource() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            request.set(exchange.getRequestURI().toString());
            String item = "{\"type\":\"ArrangementSections\",\"id\":\"3\",\"attributes\":{\"sections\":[{\"label\":\"Verse\",\"lyrics\":\"Be thou my vision\",\"breaks_at\":null}]}}";
            byte[] body = ("{\"data\":" + (exchange.getRequestURI().getPath().endsWith("/3/") ? item : "[" + item + "]") + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Verse", client.services().song("1").arrangement("2").sections().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getSections().get(0).get("label").asText());
            assertTrue(request.get().endsWith("/songs/1/arrangements/2/sections/?per_page=10"));
            assertEquals("Be thou my vision", client.services().song("1").arrangement("2").sections().api().get("3").execute().body().get().getSections().get(0).get("lyrics").asText());
            assertTrue(request.get().endsWith("/songs/1/arrangements/2/sections/3/"));
        } finally { server.stop(0); }
    }
}
