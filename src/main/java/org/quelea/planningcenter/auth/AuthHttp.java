package org.quelea.planningcenter.auth;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Objects;

/** Shared HTTP and form-encoding support for the synchronous OAuth clients. */
final class AuthHttp {
    private AuthHttp() { }

    static HttpClient newClient() {
        return HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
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

    static HttpResponse<InputStream> post(HttpClient client, URI uri, String form) throws IOException {
        HttpRequest request = HttpRequest.newBuilder(uri)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(form, StandardCharsets.UTF_8))
                .build();
        try {
            return client.send(request, HttpResponse.BodyHandlers.ofInputStream());
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while sending OAuth request", ex);
        }
    }

    static boolean successful(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }
}
