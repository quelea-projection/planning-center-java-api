package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.quelea.planningcenter.http.ApiUrl;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class FileUploadTest {
    @Test void streamsFileContentsWhenTheUploadIsExecuted(@TempDir Path directory) throws Exception {
        Path file = directory.resolve("sample.txt");
        Files.writeString(file, "old contents");
        ApiRequestBody fileBody = ApiRequestBody.fromFile(file, ApiMediaType.get("text/plain"));
        Files.writeString(file, "updated contents");
        AtomicReference<String> received = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/v2/files", exchange -> {
            received.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
        });
        server.start();
        try {
            String base = "http://127.0.0.1:" + server.getAddress().getPort();
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", base + "/");
            try (var response = client.uploadFile("sample.txt", fileBody, ApiUrl.get(base + "/v2/files")).execute()) {
                assertEquals(204, response.code());
            }
            assertTrue(received.get().contains("filename=\"sample.txt\""));
            assertTrue(received.get().contains("updated contents"));
            assertFalse(received.get().contains("old contents"));
        } finally { server.stop(0); }
    }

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
            try (org.quelea.planningcenter.http.ApiResponse<org.quelea.planningcenter.http.ApiResponseBody> response = client.uploadFile("hello.txt", ApiRequestBody.create("contents", ApiMediaType.get("text/plain")), ApiUrl.get(base + "/v2/files")).execute()) {
                assertEquals(200, response.code()); assertTrue(response.body().string().contains("file-uuid"));
            }
            assertEquals("Basic aWQ6c2VjcmV0", authorization.get());
            assertTrue(contentType.get().startsWith("multipart/form-data;"));
            assertTrue(body.get().contains("name=\"file\"; filename=\"hello.txt\"")); assertTrue(body.get().contains("contents"));
        } finally { server.stop(0); }
    }
}
