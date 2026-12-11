package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class SongScheduleTest {
    @Test void readsScheduleCollectionAndSingleResource() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            request.set(exchange.getRequestURI().toString());
            String item = "{\"type\":\"SongSchedule\",\"id\":\"3\",\"attributes\":{\"arrangement_name\":\"Original\",\"plan_visible\":true}}";
            byte[] body = ("{\"data\":" + (exchange.getRequestURI().getPath().endsWith("/3/") ? item : "[" + item + "]") + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Original", client.services().song("1").schedules().api().get(Collections.singletonMap("filter", "most_recent")).execute().body().get().get(0).getArrangementName());
            assertTrue(request.get().contains("/songs/1/song_schedules/?filter=most_recent"));
            assertTrue(client.services().song("1").schedule("3").api().get().execute().body().get().isPlanVisible());
            assertTrue(request.get().endsWith("/songs/1/song_schedules/3/"));
        } finally { server.stop(0); }
    }
}
