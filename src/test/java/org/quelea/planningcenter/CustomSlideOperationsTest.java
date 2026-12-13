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
import org.quelea.planningcenter.model.services.Attachment;
import org.quelea.planningcenter.model.services.CustomSlide;
import org.quelea.planningcenter.model.services.Item;
import org.quelea.planningcenter.path.services.CustomSlidePath;
import org.quelea.planningcenter.path.services.CustomSlidesPath;
import org.quelea.planningcenter.service.services.CustomSlideWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class CustomSlideOperationsTest {
    @Test void readsCreatesUpdatesAndDeletesSlidesAtDocumentedPaths() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            String item = "{\"type\":\"CustomSlide\",\"id\":\"4\",\"attributes\":{\"body\":\"Welcome\",\"enabled\":true,\"label\":\"Title\",\"order\":2},\"relationships\":{\"item\":{\"data\":{\"type\":\"Item\",\"id\":\"3\"}},\"attachment\":{\"data\":{\"type\":\"Attachment\",\"id\":\"7\"}}}}";
            boolean list = exchange.getRequestMethod().equals("GET") && path.endsWith("/custom_slides/");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            CustomSlidesPath collection = client.services().serviceType("1").plan("2").item("3").customSlides();
            CustomSlidePath individual = client.services().serviceType("1").plan("2").item("3").customSlide("4");
            CustomSlide slide = collection.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertEquals("Welcome", slide.getBody());
            assertTrue(slide.isEnabled());
            assertEquals(2, slide.getOrder());
            assertEquals("3", slide.getItem().getId());
            assertEquals("7", slide.getAttachment().getId());
            assertEquals("Title", individual.api().get(Collections.singletonMap("fields[CustomSlide]", "label")).execute().body().get().getLabel());
            assertTrue(collection.api().create(CustomSlideWrite.document(null, mapper.createObjectNode().put("body", "Welcome").put("enabled", true))).execute().isSuccessful());
            assertTrue(individual.api().update(CustomSlideWrite.document("4", mapper.createObjectNode().put("body", "Changed"))).execute().isSuccessful());
            assertTrue(individual.api().delete().execute().isSuccessful());
            assertEquals("GET /services/v2/service_types/1/plans/2/items/3/custom_slides/?per_page=10", requests.get(0));
            assertEquals("GET /services/v2/service_types/1/plans/2/items/3/custom_slides/4/?fields%5BCustomSlide%5D=label", requests.get(1));
            assertEquals("POST /services/v2/service_types/1/plans/2/items/3/custom_slides/", requests.get(2));
            assertEquals("CustomSlide", mapper.readTree(bodies.get(2)).at("/data/type").asText());
            assertEquals("Changed", mapper.readTree(bodies.get(3)).at("/data/attributes/body").asText());
            assertEquals("DELETE /services/v2/service_types/1/plans/2/items/3/custom_slides/4/", requests.get(4));
            CustomSlidesPath songSlides = client.services().song("9").lastScheduledItem("3").customSlides();
            CustomSlidePath songSlide = client.services().song("9").lastScheduledItem("3").customSlide("4");
            assertEquals("Welcome", songSlides.api().get().execute().body().get().get(0).getBody());
            assertEquals("Welcome", songSlide.api().get().execute().body().get().getBody());
            assertEquals("GET /services/v2/songs/9/last_scheduled_item/3/custom_slides/", requests.get(5));
            assertEquals("GET /services/v2/songs/9/last_scheduled_item/3/custom_slides/4/", requests.get(6));
            assertThrows(NullPointerException.class, () -> CustomSlideWrite.document(null, null));
        } finally { server.stop(0); }
    }
}
