package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class AttachmentPreviewTest {
    @Test void previewsAttachmentAndPreservesNotFound() throws Exception {
        AtomicInteger status = new AtomicInteger(200); AtomicReference<String> request = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            request.set(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath());
            String body = status.get() == 200 ? "{\"data\":{\"type\":\"AttachmentActivity\",\"id\":\"1\",\"attributes\":{\"attachment_url\":\"https://example.com/preview\"}}}" : "{\"errors\":[]}";
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8); exchange.sendResponseHeaders(status.get(), bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("https://example.com/preview", client.services().media("1").attachment("2").api().preview().execute().body().get().getAttachmentUrl());
            assertEquals("POST /services/v2/media/1/attachments/2/preview", request.get());
            status.set(404); assertEquals(404, client.services().media("1").attachment("2").api().preview().execute().code());
        } finally { server.stop(0); }
    }
}
