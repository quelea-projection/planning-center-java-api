package org.quelea.planningcenter.auth;

import lombok.AllArgsConstructor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@AllArgsConstructor
public class LocalCodeServer {

    private static final String OUTPUT = "<html><head><script>window.close();</script></head><body>You may close this window now.</body></html>";

    private final int portNumber;

    public Optional<String> getCode(Duration timeout, Runnable afterServerStarted) {
        return getCode(timeout, afterServerStarted, null);
    }

    public Optional<String> getCode(Duration timeout, Runnable afterServerStarted, String expectedState) {
        return getCode(timeout, afterServerStarted, expectedState, null);
    }

    public Optional<String> getCode(Duration timeout, Runnable afterServerStarted, String expectedState, String expectedPath) {
        long deadline = System.nanoTime() + timeout.toNanos();
        try (ServerSocket server = new ServerSocket()) {
            server.bind(new InetSocketAddress("127.0.0.1", portNumber));
            if (afterServerStarted != null) {
                afterServerStarted.run();
            }
            while (System.nanoTime() < deadline) {
                server.setSoTimeout(remainingMillis(deadline));
                try (Socket socket = server.accept()) {
                    socket.setSoTimeout(remainingMillis(deadline));
                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(socket.getInputStream(), StandardCharsets.US_ASCII));
                    String firstLine = reader.readLine();
                    Optional<String> code = firstLine == null
                            ? Optional.empty() : parseCode(firstLine, expectedState, expectedPath);
                    String body = code.isPresent() ? OUTPUT : "Invalid authorization callback.";
                    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
                    String status = code.isPresent() ? "200 OK" : "400 Bad Request";
                    String headers = "HTTP/1.1 " + status
                            + "\r\nContent-Type: text/html; charset=utf-8"
                            + "\r\nContent-Length: " + bytes.length
                            + "\r\nConnection: close\r\n\r\n";
                    socket.getOutputStream().write(headers.getBytes(StandardCharsets.US_ASCII));
                    socket.getOutputStream().write(bytes);
                    if (code.isPresent()) {
                        return code;
                    }
                } catch (SocketTimeoutException ex) {
                    return Optional.empty();
                } catch (IOException ex) {
                    // A disconnected local client should not abort the login attempt.
                }
            }
            return Optional.empty();
        } catch (SocketTimeoutException ex) {
            return Optional.empty();
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }

    private static int remainingMillis(long deadline) throws SocketTimeoutException {
        long remaining = deadline - System.nanoTime();
        if (remaining <= 0) {
            throw new SocketTimeoutException();
        }
        return (int) Math.min(Integer.MAX_VALUE,
                Math.max(1, TimeUnit.NANOSECONDS.toMillis(remaining)));
    }

    static Optional<String> parseCode(String firstLine, String expectedState) {
        return parseCode(firstLine, expectedState, null);
    }

    static Optional<String> parseCode(String firstLine, String expectedState, String expectedPath) {
        try {
            String[] parts = firstLine.split(" ");
            if (parts.length < 3 || !"GET".equals(parts[0])) {
                return Optional.empty();
            }
            URI uri = URI.create(parts[1]);
            if (expectedPath != null && !expectedPath.equals(uri.getPath())) {
                return Optional.empty();
            }
            String query = uri.getRawQuery();
            if (query == null) {
                return Optional.empty();
            }
            Map<String, String> params = new HashMap<>();
            for (String pair : query.split("&")) {
                String[] entry = pair.split("=", 2);
                String key = URLDecoder.decode(entry[0], "UTF-8");
                if (params.containsKey(key)) {
                    return Optional.empty();
                }
                params.put(key, URLDecoder.decode(entry.length == 2 ? entry[1] : "", "UTF-8"));
            }
            if (expectedState != null && !expectedState.equals(params.get("state"))) {
                return Optional.empty();
            }
            String code = params.get("code");
            return code == null || code.isEmpty() ? Optional.empty() : Optional.of(code);
        } catch (IllegalArgumentException | UnsupportedEncodingException ex) {
            return Optional.empty();
        }
    }
}
