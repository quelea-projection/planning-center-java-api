package org.quelea.planningcenter.http;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPOutputStream;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.Path;
import org.quelea.planningcenter.http.annotation.Query;
import org.quelea.planningcenter.http.annotation.QueryMap;
import static org.junit.jupiter.api.Assertions.*;

class ApiClientTest {
    @Test void decompressesGzipForSuccessfulAndErrorResponses() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        AtomicReference<String> acceptEncoding = new AtomicReference<>();
        server.createContext("/", exchange -> {
            acceptEncoding.set(exchange.getRequestHeaders().getFirst("Accept-Encoding"));
            boolean error = exchange.getRequestURI().getPath().equals("/error");
            byte[] content = (error ? "error details" : "compressed response").getBytes(StandardCharsets.UTF_8);
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            try (GZIPOutputStream gzip = new GZIPOutputStream(output)) { gzip.write(content); }
            byte[] compressed = output.toByteArray();
            exchange.getResponseHeaders().add("Content-Encoding", "gzip");
            exchange.sendResponseHeaders(error ? 429 : 200, compressed.length);
            exchange.getResponseBody().write(compressed);
            exchange.close();
        });
        server.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/").build();
            try (ApiResponse<ApiResponseBody> response = client.rawCall("GET", client.baseUrl(), null).execute()) {
                assertEquals("compressed response", response.body().string());
                assertNull(response.headers().get("Content-Encoding"));
                assertNull(response.headers().get("Content-Length"));
            }
            try (ApiResponse<ApiResponseBody> response = client.rawCall("GET", client.baseUrl().resolve("error"), null).execute()) {
                assertEquals(429, response.code());
                assertEquals("error details", response.errorBody().string());
            }
            assertEquals("gzip", acceptEncoding.get());
        } finally { server.stop(0); }
    }
    @Test void decodesBodyCharsetAndBom() {
        assertEquals("caf\u00e9", new ApiResponseBody("caf\u00e9".getBytes(StandardCharsets.ISO_8859_1), "text/plain; charset=iso-8859-1").string());
        assertEquals("hi", new ApiResponseBody(new byte[]{(byte)0xff, (byte)0xfe, 'h', 0, 'i', 0}, "text/plain; charset=utf-8").string());
    }
    interface QueryService {
        @GET("resources/{id}") ApiCall<Void> read(@Path("id") String id,
                @Query("tag[]") List<String> tags, @QueryMap Map<String, String> query);
    }

    @Test void encodesPathAndRepeatedQueryValues() {
        ApiClient client = new ApiClient.Builder().baseUrl("https://example.com/api/").build();
        ApiUrl url = client.create(QueryService.class).read("a/b ?", List.of("one", "two words"), Map.of("where[name]", "a+b")).request().url();
        assertEquals("/api/resources/a%2Fb%20%3F", url.encodedPath());
        assertEquals(List.of("one", "two words"), url.queryParameterValues("tag[]"));
        assertEquals("a+b", url.queryParameter("where[name]"));
    }

    @Test void sameOriginRedirectRetainsAuthorization() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        AtomicReference<String> authorization = new AtomicReference<>();
        server.createContext("/start", exchange -> {
            exchange.getResponseHeaders().add("Location", "/done");
            exchange.sendResponseHeaders(302, -1); exchange.close();
        });
        server.createContext("/done", exchange -> {
            authorization.set(exchange.getRequestHeaders().getFirst("Authorization"));
            byte[] body = "ok".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        });
        server.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/")
                    .authorization(() -> "Bearer test").build();
            ApiResponse<ApiResponseBody> response = client.rawCall("GET", client.baseUrl().resolve("start"), null).execute();
            assertEquals("ok", response.body().string()); assertEquals("Bearer test", authorization.get());
            assertEquals("/done", response.raw().request().url().encodedPath());
        } finally { server.stop(0); }
    }

    @Test void headRemainsHeadAfterSeeOtherRedirect() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        AtomicReference<String> redirectedMethod = new AtomicReference<>();
        server.createContext("/start", exchange -> {
            exchange.getResponseHeaders().add("Location", "/done");
            exchange.sendResponseHeaders(303, -1);
            exchange.close();
        });
        server.createContext("/done", exchange -> {
            redirectedMethod.set(exchange.getRequestMethod());
            exchange.sendResponseHeaders(200, -1);
            exchange.close();
        });
        server.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/").build();
            try (ApiResponse<ApiResponseBody> response = client.rawCall("HEAD", client.baseUrl().resolve("start"), null).execute()) {
                assertEquals(200, response.code());
                assertEquals("HEAD", redirectedMethod.get());
                assertEquals("HEAD", response.raw().request().method());
            }
        } finally { server.stop(0); }
    }

    @Test void crossOriginRedirectDoesNotForwardCredentialOrBody() throws Exception {
        HttpServer destination = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        AtomicInteger received = new AtomicInteger();
        destination.createContext("/", exchange -> { received.incrementAndGet(); exchange.sendResponseHeaders(200, -1); exchange.close(); });
        destination.start();
        HttpServer origin = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        origin.createContext("/start", exchange -> {
            exchange.getResponseHeaders().add("Location", "http://127.0.0.1:" + destination.getAddress().getPort() + "/");
            exchange.sendResponseHeaders(307, -1); exchange.close();
        });
        origin.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + origin.getAddress().getPort() + "/")
                    .authorization(() -> "Bearer secret").build();
            ApiRequestBody body = ApiRequestBody.create("sensitive", ApiMediaType.get("text/plain"));
            assertThrows(IOException.class, () -> client.rawCall("POST", client.baseUrl().resolve("start"), body).execute());
            assertEquals(0, received.get());
        } finally { origin.stop(0); destination.stop(0); }
    }

    @Test void crossOriginDownloadRedirectDropsAuthorization() throws Exception {
        HttpServer destination = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        AtomicReference<String> authorization = new AtomicReference<>("not contacted");
        destination.createContext("/file", exchange -> {
            authorization.set(exchange.getRequestHeaders().getFirst("Authorization"));
            byte[] content = "download".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, content.length);
            exchange.getResponseBody().write(content);
            exchange.close();
        });
        destination.start();
        HttpServer origin = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        origin.createContext("/start", exchange -> {
            exchange.getResponseHeaders().add("Location", "http://127.0.0.1:" + destination.getAddress().getPort() + "/file");
            exchange.sendResponseHeaders(302, -1);
            exchange.close();
        });
        origin.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + origin.getAddress().getPort() + "/")
                    .authorization(() -> "Bearer secret").build();
            try (ApiResponse<ApiResponseBody> response = client.rawCall("GET", client.baseUrl().resolve("start"), null).execute()) {
                assertEquals("download", response.body().string());
            }
            assertNull(authorization.get());
        } finally { origin.stop(0); destination.stop(0); }
    }

    @Test void asynchronousCallAndCloneRemainIndependent() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> { byte[] bytes="ok".getBytes(StandardCharsets.UTF_8); exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close(); });
        server.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/").build();
            ApiCall<ApiResponseBody> call = client.rawCall("GET", client.baseUrl(), null);
            CompletableFuture<String> result = new CompletableFuture<>();
            call.enqueue(new ApiCallback<>() {
                @Override public void onResponse(ApiCall<ApiResponseBody> c, ApiResponse<ApiResponseBody> response) { result.complete(response.body().string()); }
                @Override public void onFailure(ApiCall<ApiResponseBody> c, Throwable failure) { result.completeExceptionally(failure); }
            });
            assertEquals("ok", result.get(5, TimeUnit.SECONDS));
            assertThrows(IllegalStateException.class, call::execute);
            assertEquals("ok", call.clone().execute().body().string());
        } finally { server.stop(0); }
    }

    @Test void cancelStopsAnInFlightAsynchronousRequest() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        CountDownLatch received = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        server.createContext("/", exchange -> {
            received.countDown();
            try { release.await(5, TimeUnit.SECONDS); }
            catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
            finally { exchange.close(); }
        });
        server.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/").build();
            ApiCall<ApiResponseBody> call = client.rawCall("GET", client.baseUrl(), null);
            CompletableFuture<Throwable> result = new CompletableFuture<>();
            call.enqueue(new ApiCallback<>() {
                @Override public void onResponse(ApiCall<ApiResponseBody> c, ApiResponse<ApiResponseBody> response) {
                    result.completeExceptionally(new AssertionError("Canceled call returned a response"));
                }
                @Override public void onFailure(ApiCall<ApiResponseBody> c, Throwable failure) { result.complete(failure); }
            });
            assertTrue(received.await(5, TimeUnit.SECONDS));
            call.cancel();
            assertTrue(result.get(5, TimeUnit.SECONDS) instanceof IOException);
            assertTrue(call.isCanceled());
        } finally { release.countDown(); server.stop(0); }
    }

    @Test void requestTimeoutIsReportedAsAnIoFailure() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        CountDownLatch release = new CountDownLatch(1);
        server.createContext("/", exchange -> {
            try { release.await(5, TimeUnit.SECONDS); }
            catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
            finally { exchange.close(); }
        });
        server.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/")
                    .timeout(Duration.ofMillis(250)).build();
            assertThrows(IOException.class, () -> client.rawCall("GET", client.baseUrl(), null).execute());
        } finally { release.countDown(); server.stop(0); }
    }

    @Test void requestTimeoutIncludesAStalledResponseBody() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        CountDownLatch bodyStarted = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        server.createContext("/", exchange -> {
            try {
                exchange.sendResponseHeaders(200, 100);
                exchange.getResponseBody().write('x');
                exchange.getResponseBody().flush();
                bodyStarted.countDown();
                release.await(10, TimeUnit.SECONDS);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            } finally { exchange.close(); }
        });
        server.start();
        try {
            ApiClient client = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/")
                    .timeout(Duration.ofSeconds(1)).build();
            ApiCall<ApiResponseBody> call = client.rawCall("GET", client.baseUrl(), null);
            CompletableFuture<Throwable> result = new CompletableFuture<>();
            call.enqueue(new ApiCallback<>() {
                @Override public void onResponse(ApiCall<ApiResponseBody> c, ApiResponse<ApiResponseBody> response) {
                    result.completeExceptionally(new AssertionError("Stalled response completed"));
                }
                @Override public void onFailure(ApiCall<ApiResponseBody> c, Throwable failure) { result.complete(failure); }
            });
            assertTrue(bodyStarted.await(5, TimeUnit.SECONDS), "server did not start the response body");
            Throwable failure = result.get(4, TimeUnit.SECONDS);
            assertInstanceOf(HttpTimeoutException.class, failure);
            assertTrue(failure.getMessage().contains("timed out"));
            assertFalse(call.isCanceled(), "timeout is distinct from explicit cancellation");
        } finally { release.countDown(); server.stop(0); }
    }
}
