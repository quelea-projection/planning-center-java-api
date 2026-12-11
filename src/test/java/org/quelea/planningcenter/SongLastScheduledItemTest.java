package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SongLastScheduledItemTest {
    @Test void readsLastItemForServiceType() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            request.set(e.getRequestURI().toString());
            byte[] data = "{\"data\":{\"type\":\"Item\",\"id\":\"3\",\"attributes\":{\"title\":\"Hymn\"}}}".getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Hymn", c.services().song("1").api().lastScheduledItem("5").execute().body().get().getTitle());
            assertEquals("/services/v2/songs/1/last_scheduled_item?service_type=5", request.get());
        } finally { server.stop(0); }
    }
}
