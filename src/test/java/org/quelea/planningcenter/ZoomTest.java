package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.DeserializationFeature;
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
import org.quelea.planningcenter.model.services.Attachment;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.model.services.Zoom;
import org.quelea.planningcenter.path.services.ZoomPath;
import org.quelea.planningcenter.path.services.ZoomsPath;
import org.quelea.planningcenter.service.services.ZoomWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class ZoomTest {
    @Test void readsCreatesUpdatesAndDeletesAttachmentZooms() throws Exception {
        List<String> paths = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            paths.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buf = new byte[256]; int n;
            while ((n = exchange.getRequestBody().read(buf)) != -1) out.write(buf, 0, n);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            String item = "{\"type\":\"Zoom\",\"id\":\"3\",\"attributes\":{\"aspect_ratio\":1.777,\"x_offset\":0.2,\"y_offset\":0.1,\"zoom_level\":2.0},\"relationships\":{\"person\":{\"data\":{\"type\":\"Person\",\"id\":\"8\"}},\"attachment\":{\"data\":{\"type\":\"Attachment\",\"id\":\"2\"}}}}";
            boolean list = exchange.getRequestMethod().equals("GET") && exchange.getRequestURI().getPath().endsWith("/zooms/");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule()).configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ZoomsPath list = client.services().media("1").attachment("2").zooms();
            ZoomPath item = client.services().media("1").attachment("2").zoom("3");
            Zoom zoom = list.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertEquals(1.777, zoom.getAspectRatio());
            assertEquals("8", zoom.getPerson().getId());
            assertEquals("2", zoom.getAttachment().getId());
            assertEquals(2.0, item.api().get().execute().body().get().getZoomLevel());
            assertTrue(list.api().create(ZoomWrite.document(null, mapper.createObjectNode().put("zoom_level", 2.0).put("aspect_ratio", 1.777))).execute().isSuccessful());
            assertTrue(item.api().update(ZoomWrite.document("3", mapper.createObjectNode().put("x_offset", 0.3))).execute().isSuccessful());
            assertTrue(item.api().delete().execute().isSuccessful());
            assertEquals("GET /services/v2/media/1/attachments/2/zooms/?per_page=10", paths.get(0));
            assertEquals("GET /services/v2/media/1/attachments/2/zooms/3/", paths.get(1));
            assertEquals("POST /services/v2/media/1/attachments/2/zooms/", paths.get(2));
            assertEquals("PATCH /services/v2/media/1/attachments/2/zooms/3/", paths.get(3));
            assertEquals("DELETE /services/v2/media/1/attachments/2/zooms/3/", paths.get(4));
            assertEquals("Zoom", mapper.readTree(bodies.get(2)).at("/data/type").asText());
            assertEquals(1.777, mapper.readTree(bodies.get(2)).at("/data/attributes/aspect_ratio").asDouble());
            assertEquals("3", mapper.readTree(bodies.get(3)).at("/data/id").asText());
            assertEquals(0.3, mapper.readTree(bodies.get(3)).at("/data/attributes/x_offset").asDouble());
        } finally { server.stop(0); }
    }
}
