package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.AttachmentWrite;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AttachmentWriteTest {
    @Test void createsArrangementAttachmentAndReadsUpdatesDeletesMediaAttachment() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) body.write(buffer, 0, count);
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath() + " " + new String(body.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            byte[] reply = "{\"data\":{\"type\":\"Attachment\",\"id\":\"3\",\"attributes\":{\"filename\":\"file.pdf\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, reply.length); exchange.getResponseBody().write(reply); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            com.fasterxml.jackson.databind.node.ObjectNode attrs = new ObjectMapper().createObjectNode().put("filename", "file.pdf");
            assertEquals("file.pdf", client.services().song("1").arrangement("2").attachments().api().create(AttachmentWrite.document(null, attrs)).execute().body().get().getFilename());
            assertEquals("file.pdf", client.services().media("1").attachment("3").api().get().execute().body().get().getFilename());
            assertTrue(client.services().media("1").attachment("3").api().update(AttachmentWrite.document("3", attrs)).execute().isSuccessful());
            assertTrue(client.services().media("1").attachment("3").api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("POST /services/v2/songs/1/arrangements/2/attachments/ "));
            assertTrue(requests.get(2).startsWith("PATCH /services/v2/media/1/attachments/3/ "));
            assertTrue(requests.get(3).startsWith("DELETE /services/v2/media/1/attachments/3/ "));
        } finally { server.stop(0); }
    }
}
