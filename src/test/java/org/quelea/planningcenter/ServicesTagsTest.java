package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServicesTagsTest {
    @Test void readsTagGroupsAndTagsAtDocumentedPaths() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            paths.add(exchange.getRequestURI().toString());
            boolean group = path.contains("tag_groups") && !path.contains("/tags/") && !path.endsWith("/folder/");
            boolean folder = path.endsWith("/folder/");
            boolean list = path.endsWith("/tags/") || path.endsWith("/tag_groups/");
            String type = folder ? "Folder" : group ? "TagGroup" : "Tag";
            String attributes = group ? "{\"name\":\"Instruments\",\"allow_multiple_selections\":true,\"tags_for\":\"person\"}" : "{\"name\":\"Music\"}";
            String data = "{\"type\":\"" + type + "\",\"id\":\"5\",\"attributes\":" + attributes + "}";
            byte[] body = ("{\"data\":" + (list ? "[" + data + "]" : data) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Instruments", client.services().tagGroups().api().get(Collections.singletonMap("where[tags_for]", "person")).execute().body().get().get(0).getName());
            assertEquals(Boolean.TRUE, client.services().tagGroup("5").api().get().execute().body().get().getAllowMultipleSelections());
            assertEquals("Music", client.services().tagGroup("5").tags().api().get().execute().body().get().get(0).getName());
            assertNotNull(client.services().tagGroup("5").folder().api().get().execute().body().get());
            assertEquals("Music", client.services().media("1").tag("5").api().get().execute().body().get().getName());
            assertEquals("Music", client.services().media("1").tags().api().get().execute().body().get().get(0).getName());
            assertEquals("Music", client.services().person("2").tags().api().get().execute().body().get().get(0).getName());
            assertEquals("Music", client.services().song("3").tags().api().get().execute().body().get().get(0).getName());
            assertEquals("Music", client.services().song("3").arrangement("4").tags().api().get().execute().body().get().get(0).getName());
            assertTrue(paths.get(0).contains("where%5Btags_for%5D=person"));
            assertEquals("/services/v2/tag_groups/5/tags/", paths.get(2));
            assertEquals("/services/v2/tag_groups/5/folder/", paths.get(3));
            assertEquals("/services/v2/media/1/tags/5/", paths.get(4));
            assertEquals("/services/v2/media/1/tags/", paths.get(5));
            assertEquals("/services/v2/people/2/tags/", paths.get(6));
            assertEquals("/services/v2/songs/3/tags/", paths.get(7));
            assertEquals("/services/v2/songs/3/arrangements/4/tags/", paths.get(8));
        } finally { server.stop(0); }
    }
}
