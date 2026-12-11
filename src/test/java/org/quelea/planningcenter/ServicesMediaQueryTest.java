package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.MediaWrite;
import static org.junit.jupiter.api.Assertions.*;

class ServicesMediaQueryTest {
    @Test void supportsFiltersIncludesAndSparseFieldsAcrossReadsAndWrites() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            boolean schedule = path.contains("/media_schedules/");
            boolean list = path.endsWith("/media/") && exchange.getRequestMethod().equals("GET");
            String item = schedule ? "{\"type\":\"MediaSchedule\",\"id\":\"3\",\"attributes\":{\"plan_dates\":\"Sunday\"}}" : "{\"type\":\"Media\",\"id\":\"3\",\"attributes\":{\"title\":\"Welcome\"},\"relationships\":{\"attachments\":{\"data\":[{\"type\":\"Attachment\",\"id\":\"4\"}]}}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + ",\"included\":[{\"type\":\"Attachment\",\"id\":\"4\",\"attributes\":{\"filename\":\"intro.pdf\"}}]}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ObjectMapper mapper = new ObjectMapper();
            assertEquals("intro.pdf", client.services().media().api().get().execute().body().get().get(0).getAttachments().get(0).getFilename());
            assertEquals("Welcome", client.services().media().api().get(Collections.singletonMap("filter", "video")).execute().body().get().get(0).getTitle());
            assertEquals("Welcome", client.services().media().api().getWithParams(Collections.singletonMap("fields[Media]", "title")).execute().body().get().get(0).getTitle());
            assertEquals("Welcome", client.services().media("3").api().get(Collections.singletonMap("include", "attachments")).execute().body().get().getTitle());
            assertTrue(client.services().media("3").api().update(MediaWrite.document("3", mapper.createObjectNode().put("title", "Welcome")), Collections.singletonMap("fields[Media]", "title")).execute().isSuccessful());
            assertTrue(client.services().media().api().create(MediaWrite.document(null, mapper.createObjectNode().put("title", "Welcome")), Collections.singletonMap("include", "attachments")).execute().isSuccessful());
            assertEquals("Sunday", client.services().media("1").schedule("3").api().get(Collections.singletonMap("fields[MediaSchedule]", "plan_dates")).execute().body().get().getPlanDates());
            assertEquals("GET /services/v2/media/?include=attachments", requests.get(0));
            assertEquals("GET /services/v2/media/?filter=video&include=attachments", requests.get(1));
            assertEquals("GET /services/v2/media/?fields%5BMedia%5D=title", requests.get(2));
            assertEquals("GET /services/v2/media/3/?include=attachments", requests.get(3));
            assertEquals("PATCH /services/v2/media/3/?fields%5BMedia%5D=title", requests.get(4));
            assertEquals("POST /services/v2/media/?include=attachments", requests.get(5));
            assertEquals("GET /services/v2/media/1/media_schedules/3/?fields%5BMediaSchedule%5D=plan_dates", requests.get(6));
        } finally { server.stop(0); }
    }
}
