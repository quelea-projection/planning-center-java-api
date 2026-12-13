package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class PlanNotesTest {
    @Test void readsNotesAndCategories() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            boolean category = exchange.getRequestURI().getPath().contains("plan_note_categories");
            String resource = category
                ? "{\"type\":\"PlanNoteCategory\",\"id\":\"2\",\"attributes\":{\"name\":\"Music\",\"sequence\":1}}"
                : "{\"type\":\"PlanNote\",\"id\":\"1\",\"attributes\":{\"content\":\"Start quietly\",\"category_name\":\"Music\"}}";
            byte[] body = ("{\"data\":[" + resource + "]}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Start quietly", client.services().serviceType("1").plan("2").notes().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getContent());
            assertEquals("Music", client.services().serviceType("1").planNoteCategories().api().get().execute().body().get().get(0).getName());
        } finally { server.stop(0); }
    }
    @Test void createsPlanNoteAndReadsUpdatesAndDeletesTemplateNote() throws Exception {
        java.util.List<String> requests = new java.util.ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[256]; int n;
            while ((n = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, n);
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath() + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            byte[] bytes = "{\"data\":{\"type\":\"PlanNote\",\"id\":\"3\",\"attributes\":{\"content\":\"Hello\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            org.quelea.planningcenter.http.ApiRequestBody create = org.quelea.planningcenter.service.services.PlanNoteWrite.content(null, "Hello", "9");
            assertTrue(client.services().serviceType("1").plan("2").notes().api().create(create).execute().isSuccessful());
            org.quelea.planningcenter.service.services.PlanNoteService note = client.services().serviceType("1").planTemplate("4").note("3").api();
            assertEquals("Hello", note.get().execute().body().get().getContent());
            assertTrue(note.update(org.quelea.planningcenter.service.services.PlanNoteWrite.content("3", "Updated", null)).execute().isSuccessful());
            assertTrue(note.delete().execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("POST /services/v2/service_types/1/plans/2/notes/ "));
            assertTrue(requests.get(0).contains("\"plan_note_category\""));
            assertTrue(requests.get(2).startsWith("PATCH /services/v2/service_types/1/plan_templates/4/notes/3/ "));
            assertTrue(requests.get(3).startsWith("DELETE /services/v2/service_types/1/plan_templates/4/notes/3/ "));
        } finally { server.stop(0); }
    }
    @Test void readsIndividualAndAssociatedCategories() throws Exception {
        java.util.List<String> paths = new java.util.ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            paths.add(exchange.getRequestURI().getPath());
            byte[] body = "{\"data\":{\"type\":\"PlanNoteCategory\",\"id\":\"5\",\"attributes\":{\"name\":\"Music\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Music", client.services().serviceType("1").planNoteCategory("5").api().get().execute().body().get().getName());
            assertEquals("5", client.services().serviceType("1").planTemplate("2").note("3").category().api().get().execute().body().get().getId());
            assertTrue(paths.get(0).endsWith("/service_types/1/plan_note_categories/5/"));
            assertTrue(paths.get(1).endsWith("/plan_templates/2/notes/3/plan_note_category/"));
        } finally { server.stop(0); }
    }
}
