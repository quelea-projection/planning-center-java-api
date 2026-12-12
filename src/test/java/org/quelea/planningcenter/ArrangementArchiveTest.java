package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArrangementArchiveTest {
    @Test void archivesAndRestoresThroughUnscopedRoute() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            paths.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getRawPath());
            exchange.sendResponseHeaders(204, -1); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertTrue(client.services().song("1").arrangement("2").api().archive().execute().isSuccessful());
            assertTrue(client.services().song("1").api().unarchiveArrangement("2").execute().isSuccessful());
            assertTrue(client.services().song("1").arrangement("2").api().unarchive().execute().isSuccessful());
            assertEquals(Arrays.asList("POST /services/v2/songs/1/arrangements/2/archive", "POST /services/v2/songs/1/unscoped_arrangements/2/unarchive", "POST /services/v2/songs/1/arrangements/2/unarchive"), paths);
        } finally { server.stop(0); }
    }
}
