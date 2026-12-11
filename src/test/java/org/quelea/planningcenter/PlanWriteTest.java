package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PlanWrite;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PlanWriteTest {
    @Test void createsUpdatesAndDeletesPlans() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) body.write(buffer, 0, count);
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath() + " " + new String(body.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            byte[] reply = "{\"data\":{\"type\":\"Plan\",\"id\":\"2\",\"attributes\":{\"title\":\"Sunday\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, reply.length); exchange.getResponseBody().write(reply); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ObjectNode attributes = new ObjectMapper().createObjectNode().put("title", "Sunday").put("public", true);
            assertEquals("Sunday", client.services().serviceType("1").plans().api().create(PlanWrite.document(null, attributes)).execute().body().get().getTitle());
            assertTrue(client.services().serviceType("1").plan("2").api().update(PlanWrite.document("2", attributes)).execute().isSuccessful());
            assertTrue(client.services().serviceType("1").plan("2").api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("POST /services/v2/service_types/1/plans/ "));
            assertTrue(requests.get(0).contains("\"public\":true"));
            assertTrue(requests.get(1).startsWith("PATCH /services/v2/service_types/1/plans/2/ "));
            assertTrue(requests.get(1).contains("\"id\":\"2\""));
            assertTrue(requests.get(2).startsWith("DELETE /services/v2/service_types/1/plans/2/ "));
        } finally { server.stop(0); }
    }
}
