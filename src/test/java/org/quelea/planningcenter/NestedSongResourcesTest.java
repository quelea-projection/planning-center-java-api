package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.path.services.ArrangementPath;
import org.quelea.planningcenter.path.services.ItemPath;
import org.quelea.planningcenter.service.services.ArrangementWrite;
import org.quelea.planningcenter.service.services.ItemWrite;
import static org.junit.jupiter.api.Assertions.*;

class NestedSongResourcesTest {
    @Test void accessesLastScheduledItemAndUnscopedArrangement() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); requests.add(e.getRequestMethod() + " " + path);
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = e.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            String type = path.contains("/item_note_category/") ? "ItemNoteCategory" : path.contains("/unscoped_arrangements/") ? "Arrangement" : "Item";
            byte[] data = ("{\"data\":{\"type\":\"" + type + "\",\"id\":\"4\",\"attributes\":{}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ObjectMapper mapper = new ObjectMapper();
            ItemPath item = c.services().song("1").lastScheduledItem("4");
            assertEquals("4", item.api().get().execute().body().get().getId());
            assertTrue(item.api().update(ItemWrite.document("4", mapper.createObjectNode().put("title", "Welcome"))).execute().isSuccessful());
            assertTrue(item.api().delete().execute().isSuccessful());
            assertEquals("4", item.itemNote("5").category("4").api().get().execute().body().get().getId());
            ArrangementPath arrangement = c.services().song("1").unscopedArrangement("4");
            assertTrue(arrangement.api().update(ArrangementWrite.document("4", mapper.createObjectNode().put("name", "Original"))).execute().isSuccessful());
            assertTrue(arrangement.api().delete().execute().isSuccessful());
            assertEquals("GET /services/v2/songs/1/last_scheduled_item/4/", requests.get(0));
            assertEquals("PATCH /services/v2/songs/1/last_scheduled_item/4/", requests.get(1));
            assertEquals("DELETE /services/v2/songs/1/last_scheduled_item/4/", requests.get(2));
            assertEquals("GET /services/v2/songs/1/last_scheduled_item/4/item_notes/5/item_note_category/4/", requests.get(3));
            assertEquals("PATCH /services/v2/songs/1/unscoped_arrangements/4/", requests.get(4));
            assertEquals("DELETE /services/v2/songs/1/unscoped_arrangements/4/", requests.get(5));
            assertEquals("Welcome", mapper.readTree(bodies.get(1)).at("/data/attributes/title").asText());
            assertEquals("Original", mapper.readTree(bodies.get(4)).at("/data/attributes/name").asText());
        } finally { server.stop(0); }
    }
}
