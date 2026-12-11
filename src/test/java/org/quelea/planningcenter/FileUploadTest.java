package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class FileUploadTest {
    @Test void sendsAuthenticatedMultipartFileAndReturnsResponse() throws Exception {
        AtomicReference<String> body = new AtomicReference<>(); AtomicReference<String> authorization = new AtomicReference<>(); AtomicReference<String> contentType = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/v2/files", exchange -> {
            authorization.set(exchange.getRequestHeaders().getFirst("Authorization")); contentType.set(exchange.getRequestHeaders().getFirst("Content-Type"));
            java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream(); byte[] chunk = new byte[256]; int n;
            while ((n = exchange.getRequestBody().read(chunk)) != -1) bytes.write(chunk, 0, n);
            body.set(new String(bytes.toByteArray(), StandardCharsets.UTF_8));
            byte[] reply = "{\"data\":[{\"type\":\"File\",\"id\":\"file-uuid\"}]}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, reply.length); exchange.getResponseBody().write(reply); exchange.close();
        }); server.start();
        try {
            String base = "http://127.0.0.1:" + server.getAddress().getPort();
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", base + "/");
            try (okhttp3.Response response = client.uploadFile("hello.txt", RequestBody.create("contents", MediaType.get("text/plain")), HttpUrl.get(base + "/v2/files")).execute()) {
                assertEquals(200, response.code()); assertTrue(response.body().string().contains("file-uuid"));
            }
            assertEquals(okhttp3.Credentials.basic("id", "secret"), authorization.get());
            assertTrue(contentType.get().startsWith("multipart/form-data;"));
            assertTrue(body.get().contains("name=\"file\"; filename=\"hello.txt\"")); assertTrue(body.get().contains("contents"));
        } finally { server.stop(0); }
    }
}
