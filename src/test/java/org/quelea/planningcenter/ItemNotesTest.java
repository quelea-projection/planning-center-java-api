package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Item;
import org.quelea.planningcenter.model.services.ItemNote;
import org.quelea.planningcenter.model.services.ItemNoteCategory;
import org.quelea.planningcenter.model.services.ServiceType;
import org.quelea.planningcenter.path.services.ItemNoteCategoriesPath;
import org.quelea.planningcenter.path.services.ItemNoteCategoryPath;
import org.quelea.planningcenter.path.services.ItemNotePath;
import org.quelea.planningcenter.path.services.ItemNotesPath;
import org.quelea.planningcenter.service.services.ItemNoteWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class ItemNotesTest {
    @Test void readsAndWritesNotesAndReadsCategories() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            boolean category = path.contains("item_note_categories") || path.contains("item_note_category");
            boolean collection = exchange.getRequestMethod().equals("GET") && (path.endsWith("/item_notes/") || path.endsWith("/item_note_categories/"));
            String item = category ? "{\"type\":\"ItemNoteCategory\",\"id\":\"7\",\"attributes\":{\"name\":\"Stage\"}}" : "{\"type\":\"ItemNote\",\"id\":\"5\",\"attributes\":{\"content\":\"Lights\"},\"relationships\":{\"item_note_category\":{\"data\":{\"type\":\"ItemNoteCategory\",\"id\":\"7\"}}}}";
            byte[] data = ("{\"data\":" + (collection ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ItemNotesPath notes = client.services().serviceType("1").plan("2").item("3").itemNotes();
            ItemNotePath note = client.services().serviceType("1").plan("2").item("3").itemNote("5");
            assertEquals("Lights", notes.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getContent());
            assertEquals("7", note.api().get().execute().body().get().getItemNoteCategory().getId());
            assertEquals("Lights", notes.api().create(ItemNoteWrite.content(null, "Lights", "7")).execute().body().get().getContent());
            assertTrue(note.api().update(ItemNoteWrite.content("5", "Changed", null)).execute().isSuccessful());
            assertTrue(note.api().delete().execute().isSuccessful());
            assertEquals("/services/v2/service_types/1/plans/2/items/3/item_notes/?per_page=10", requests.get(0).substring(4));
            assertEquals("POST /services/v2/service_types/1/plans/2/items/3/item_notes/", requests.get(2));
            assertEquals("ItemNote", mapper.readTree(bodies.get(2)).at("/data/type").asText());
            assertEquals("7", mapper.readTree(bodies.get(2)).at("/data/relationships/item_note_category/data/id").asText());
            assertEquals("Changed", mapper.readTree(bodies.get(3)).at("/data/attributes/content").asText());
            assertThrows(NullPointerException.class, () -> ItemNoteWrite.content(null, "Lights", null));
            assertThrows(IllegalArgumentException.class, () -> ItemNoteWrite.content("5", "Lights", "8"));
            assertEquals("Stage", client.services().serviceType("1").itemNoteCategories().api().get().execute().body().get().get(0).getName());
            assertEquals("Stage", client.services().serviceType("1").itemNoteCategory("7").api().get().execute().body().get().getName());
            ItemNotePath last = client.services().song("9").lastScheduledItem("3").itemNote("5");
            assertEquals("Stage", last.category().api().get().execute().body().get().getName());
            assertEquals("GET /services/v2/songs/9/last_scheduled_item/3/item_notes/5/item_note_category/", requests.get(7));
        } finally { server.stop(0); }
    }
}
