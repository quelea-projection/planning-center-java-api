package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.FolderWrite;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FolderWriteTest {
    @Test void createsUpdatesAndDeletesFolders() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) body.write(buffer, 0, count);
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath() + " " + new String(body.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            byte[] reply = "{\"data\":{\"type\":\"Folder\",\"id\":\"3\",\"attributes\":{\"name\":\"Welcome\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, reply.length); exchange.getResponseBody().write(reply); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            com.fasterxml.jackson.databind.node.ObjectNode attributes = new ObjectMapper().createObjectNode().put("name", "Welcome");
            assertEquals("Welcome", client.services().folders().api().create(FolderWrite.document(null, attributes)).execute().body().get().getName());
            assertEquals("Welcome", client.services().folder("3").api().get().execute().body().get().getName());
            assertTrue(client.services().folder("3").folders().api().get().request().url().encodedPath().endsWith("/folders/3/folders/"));
            assertTrue(client.services().folder("3").serviceTypes().api().get().request().url().encodedPath().endsWith("/folders/3/service_types/"));
            assertTrue(client.services().folder("3").api().update(FolderWrite.document("3", attributes)).execute().isSuccessful());
            assertTrue(client.services().folder("3").api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("POST /services/v2/folders/ "));
            assertTrue(requests.get(0).contains("\"type\":\"Folder\""));
            assertTrue(requests.get(2).startsWith("PATCH /services/v2/folders/3/ "));
            assertTrue(requests.get(3).startsWith("DELETE /services/v2/folders/3/ "));
        } finally { server.stop(0); }
    }
}
