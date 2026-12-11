package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class PlanTemplatesTest {
    @Test void readsTemplatesAndBuildsAssociationPaths() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            String resource = "{\"type\":\"PlanTemplate\",\"id\":\"7\",\"attributes\":{\"name\":\"Sunday\",\"item_count\":3}}";
            String body = "{\"data\":" + (path.endsWith("/7/") ? resource : "[" + resource + "]") + "}";
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8); exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Sunday", client.services().serviceType("1").planTemplates().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getName());
            assertEquals(3, client.services().serviceType("1").planTemplate("7").api().get().execute().body().get().getItemCount());
            assertTrue(client.services().serviceType("1").planTemplate("7").items().api().get().request().url().encodedPath().endsWith("/plan_templates/7/items/"));
            assertTrue(client.services().serviceType("1").planTemplate("7").notes().api().get().request().url().encodedPath().endsWith("/plan_templates/7/notes/"));
            assertTrue(client.services().serviceType("1").planTemplate("7").teamMembers().api().get().request().url().encodedPath().endsWith("/plan_templates/7/team_members/"));
        } finally { server.stop(0); }
    }
    @Test void writesTemplateUsingJsonApiDocuments() throws Exception {
        java.util.List<String> received = new java.util.ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream(); byte[] chunk = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(chunk)) != -1) output.write(chunk, 0, count);
            received.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath() + " " + new String(output.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            byte[] bytes = "{\"data\":{\"type\":\"PlanTemplate\",\"id\":\"7\",\"attributes\":{\"name\":\"Sunday\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertTrue(client.services().serviceType("1").planTemplates().api().create("Sunday").execute().isSuccessful());
            assertTrue(client.services().serviceType("1").planTemplate("7").api().update(org.quelea.planningcenter.service.services.PlanTemplateWrite.name("7", "Updated")).execute().isSuccessful());
            assertTrue(client.services().serviceType("1").planTemplate("7").api().delete().execute().isSuccessful());
            assertTrue(received.get(0).startsWith("POST /services/v2/service_types/1/plan_templates/ "));
            assertTrue(received.get(0).contains("\"type\":\"PlanTemplate\""));
            assertTrue(received.get(1).startsWith("PATCH /services/v2/service_types/1/plan_templates/7/ "));
            assertTrue(received.get(1).contains("\"id\":\"7\""));
            assertTrue(received.get(2).startsWith("DELETE /services/v2/service_types/1/plan_templates/7/ "));
        } finally { server.stop(0); }
    }
    @Test void reordersPlanAndTemplateItems() throws Exception {
        java.util.List<String> requests = new java.util.ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[128]; int n;
            while ((n = exchange.getRequestBody().read(buffer)) != -1) output.write(buffer, 0, n);
            requests.add(exchange.getRequestURI().getPath() + " " + new String(output.toByteArray(), StandardCharsets.UTF_8));
            exchange.sendResponseHeaders(204, -1); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertTrue(client.services().serviceType("1").plan("2").api().reorderItems(org.quelea.planningcenter.service.services.PlanItemReorder.sequence(java.util.Arrays.asList("5", "1"))).execute().isSuccessful());
            assertTrue(client.services().serviceType("1").planTemplate("3").api().reorderItems(org.quelea.planningcenter.service.services.PlanItemReorder.sequence(java.util.Collections.singletonList("4"))).execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("/services/v2/service_types/1/plans/2/item_reorder "));
            assertTrue(requests.get(0).contains("\"sequence\":[\"5\",\"1\"]"));
            assertTrue(requests.get(1).startsWith("/services/v2/service_types/1/plan_templates/3/item_reorder "));
        } finally { server.stop(0); }
    }
}
