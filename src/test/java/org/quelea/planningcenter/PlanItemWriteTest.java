package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.ItemWrite;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PlanItemWriteTest {
    @Test void createsUpdatesAndDeletesItems() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) body.write(buffer, 0, count);
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath() + " " + new String(body.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            byte[] reply = "{\"data\":{\"type\":\"Item\",\"id\":\"3\",\"attributes\":{\"title\":\"Welcome\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, reply.length); exchange.getResponseBody().write(reply); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            com.fasterxml.jackson.databind.node.ObjectNode attributes = new ObjectMapper().createObjectNode().put("title", "Welcome");
            assertEquals("Welcome", client.services().serviceType("1").plan("2").items().api().create(ItemWrite.document(null, attributes)).execute().body().get().getTitle());
            assertTrue(client.services().serviceType("1").plan("2").item("3").api().update(ItemWrite.document("3", attributes)).execute().isSuccessful());
            assertTrue(client.services().serviceType("1").plan("2").item("3").api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("POST /services/v2/service_types/1/plans/2/items/ "));
            assertTrue(requests.get(0).contains("\"type\":\"Item\""));
            assertTrue(requests.get(1).startsWith("PATCH /services/v2/service_types/1/plans/2/items/3/ "));
            assertTrue(requests.get(2).startsWith("DELETE /services/v2/service_types/1/plans/2/items/3/ "));
        } finally { server.stop(0); }
    }
}
