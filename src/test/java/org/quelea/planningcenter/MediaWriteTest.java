package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.MediaWrite;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MediaWriteTest {
    @Test void createsUpdatesAndDeletesMedia() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) body.write(buffer, 0, count);
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath() + " " + new String(body.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            byte[] reply = "{\"data\":{\"type\":\"Media\",\"id\":\"3\",\"attributes\":{\"title\":\"Welcome\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, reply.length); exchange.getResponseBody().write(reply); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            com.fasterxml.jackson.databind.node.ObjectNode attributes = new ObjectMapper().createObjectNode().put("title", "Welcome");
            assertEquals("Welcome", client.services().media().api().create(MediaWrite.document(null, attributes)).execute().body().get().getTitle());
            assertTrue(client.services().media("3").api().update(MediaWrite.document("3", attributes)).execute().isSuccessful());
            assertTrue(client.services().media("3").api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("POST /services/v2/media/ "));
            assertTrue(requests.get(0).contains("\"type\":\"Media\""));
            assertTrue(requests.get(1).startsWith("PATCH /services/v2/media/3/ "));
            assertTrue(requests.get(2).startsWith("DELETE /services/v2/media/3/ "));
        } finally { server.stop(0); }
    }
}
