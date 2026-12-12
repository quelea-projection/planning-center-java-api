package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AttachmentScopesAuditTest {
    @Test void readsAttachmentsAtDocumentedParentScopesAndOpensMedia() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            boolean action = exchange.getRequestURI().getPath().endsWith("/open");
            String item = action
                ? "{\"type\":\"AttachmentActivity\",\"id\":\"9\",\"attributes\":{\"attachment_url\":\"https://example.test/file\"}}"
                : "{\"type\":\"Attachment\",\"id\":\"5\",\"attributes\":{\"filename\":\"chart.pdf\"}}";
            byte[] body = ("{\"data\":" + (action ? item : "[" + item + "]") + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("chart.pdf", client.services().song("1").attachments().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getFilename());
            assertEquals("chart.pdf", client.services().song("1").arrangement("2").attachments().api().get().execute().body().get().get(0).getFilename());
            assertEquals("chart.pdf", client.services().song("1").arrangement("2").key("3").attachments().api().get().execute().body().get().get(0).getFilename());
            assertEquals("chart.pdf", client.services().serviceType("4").plan("6").attachments().api().get().execute().body().get().get(0).getFilename());
            assertEquals("chart.pdf", client.services().serviceType("4").plan("6").item("7").attachments().api().get().execute().body().get().get(0).getFilename());
            assertEquals("https://example.test/file", client.services().media("8").attachment("5").api().open().execute().body().get().getAttachmentUrl());
            assertEquals(Arrays.asList(
                "GET /services/v2/songs/1/attachments/?per_page=10",
                "GET /services/v2/songs/1/arrangements/2/attachments/",
                "GET /services/v2/songs/1/arrangements/2/keys/3/attachments/",
                "GET /services/v2/service_types/4/plans/6/attachments/",
                "GET /services/v2/service_types/4/plans/6/items/7/attachments/",
                "POST /services/v2/media/8/attachments/5/open"), requests);
        } finally { server.stop(0); }
    }
}
