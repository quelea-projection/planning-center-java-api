package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.MediaArchive;
import static org.junit.jupiter.api.Assertions.*;

class MediaArchiveTest {
    @Test void archivesImmediatelyOrAtScheduledTimeAndUnarchives() throws Exception {
        List<String> paths = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            paths.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath());
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            exchange.sendResponseHeaders(204, -1); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertTrue(client.services().media("3").api().archive().execute().isSuccessful());
            assertTrue(client.services().media("3").api().archive(MediaArchive.at("2027-03-10T00:00:00Z")).execute().isSuccessful());
            assertTrue(client.services().media("3").api().unarchive().execute().isSuccessful());
            assertEquals("POST /services/v2/media/3/archive", paths.get(0));
            assertEquals(paths.get(0), paths.get(1));
            assertEquals("POST /services/v2/media/3/unarchive", paths.get(2));
            assertEquals("", bodies.get(0));
            assertEquals("MediaArchive", new ObjectMapper().readTree(bodies.get(1)).at("/data/type").asText());
            assertEquals("2027-03-10T00:00:00Z", new ObjectMapper().readTree(bodies.get(1)).at("/data/attributes/time").asText());
        } finally { server.stop(0); }
    }
}
