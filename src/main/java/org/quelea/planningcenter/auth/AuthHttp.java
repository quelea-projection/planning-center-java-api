package org.quelea.planningcenter.auth;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/** Shared HTTP and form-encoding support for the synchronous OAuth clients. */
final class AuthHttp {
    static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10);
    private AuthHttp() { }

    static HttpClient newClient() {
        return HttpClient.newBuilder()
                .connectTimeout(REQUEST_TIMEOUT)
                // OAuth requests contain credentials in the body, so do not
                // automatically forward them to a redirect target.
                .followRedirects(HttpClient.Redirect.NEVER)
                .build();
    }

    static String form(String... fields) {
        if (fields.length % 2 != 0) throw new IllegalArgumentException("Expected form name/value pairs");
        StringBuilder encoded = new StringBuilder();
        for (int i = 0; i < fields.length; i += 2) {
            if (i != 0) encoded.append('&');
            encoded.append(URLEncoder.encode(Objects.requireNonNull(fields[i], "form name"), StandardCharsets.UTF_8));
            encoded.append('=');
            encoded.append(URLEncoder.encode(Objects.requireNonNull(fields[i + 1], "form value"), StandardCharsets.UTF_8));
        }
        return encoded.toString();
    }

    static HttpResponse<byte[]> post(HttpClient client, URI uri, String form, Duration timeout) throws IOException {
        HttpRequest request = HttpRequest.newBuilder(uri)
                .timeout(timeout)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(form, StandardCharsets.UTF_8))
                .build();
        // The request timeout alone does not reliably bound body consumption.
        // Wait for a fully buffered response under the same overall deadline.
        CompletableFuture<HttpResponse<byte[]>> response = client.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray());
        try {
            return response.get(timeout.toNanos(), TimeUnit.NANOSECONDS);
        } catch (TimeoutException ex) {
            response.cancel(true);
            throw new HttpTimeoutException("OAuth request timed out");
        } catch (InterruptedException ex) {
            response.cancel(true);
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while sending OAuth request", ex);
        } catch (ExecutionException ex) {
            if (ex.getCause() instanceof IOException ioException) throw ioException;
            throw new IOException("OAuth request failed", ex.getCause());
        }
    }

    static boolean successful(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }
}
