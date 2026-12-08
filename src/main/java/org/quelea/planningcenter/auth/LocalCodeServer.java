package org.quelea.planningcenter.auth;

import lombok.AllArgsConstructor;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousServerSocketChannel;
import java.nio.channels.AsynchronousSocketChannel;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@AllArgsConstructor
public class LocalCodeServer {

    private static final String OUTPUT = "<html><head><script>window.close();</script></head><body>You may close this window now.</body></html>";
    private static final String OUTPUT_HEADERS = "HTTP/1.1 200 OK\r\n" +
            "Content-Type: text/html\r\n" +
            "Content-Length: ";
    private static final String OUTPUT_END_OF_HEADERS = "\r\n\r\n";

    private final int portNumber;

    public Optional<String> getCode(Duration timeout, Runnable afterServerStarted) {
        return getCode(timeout, afterServerStarted, null);
    }

    public Optional<String> getCode(Duration timeout, Runnable afterServerStarted, String expectedState) {
        try (AsynchronousServerSocketChannel serverChannel = AsynchronousServerSocketChannel.open()) {
            serverChannel.bind(new InetSocketAddress("127.0.0.1", portNumber));

            if (afterServerStarted != null) {
                afterServerStarted.run();
            }

            try (AsynchronousSocketChannel clientChannel = serverChannel.accept().get(timeout.toNanos(), TimeUnit.NANOSECONDS)) {

                StringBuilder headers = new StringBuilder();
                while (clientChannel.isOpen() && (headers.indexOf("\r\n\r\n") < 0 && headers.indexOf("\n\n") < 0)) {
                    ByteBuffer buffer = ByteBuffer.allocate(32);
                    Future<Integer> readResult = clientChannel.read(buffer);
                    int count = readResult.get(timeout.toNanos(), TimeUnit.NANOSECONDS);
                    if (count < 0) return Optional.empty();
                    headers.append(new String(buffer.array(), 0, count, java.nio.charset.StandardCharsets.US_ASCII));
                }

                String firstLine = headers.toString().split("\n")[0].trim();

                byte[] toWrite = (OUTPUT_HEADERS + OUTPUT.length() + OUTPUT_END_OF_HEADERS + OUTPUT).getBytes();
                ByteBuffer toWriteBuffer = ByteBuffer.wrap(toWrite);
                clientChannel.write(toWriteBuffer).get();

                return parseCode(firstLine, expectedState);
            }
        } catch (TimeoutException | InterruptedException | ExecutionException ex) {
            return Optional.empty();
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }


    }

    static Optional<String> parseCode(String firstLine, String expectedState) {
        try {
            String[] parts = firstLine.split(" ");
            if (parts.length < 2) return Optional.empty();
            String query = java.net.URI.create(parts[1]).getRawQuery();
            if (query == null) return Optional.empty();
            java.util.Map<String, String> params = new java.util.HashMap<>();
            for (String pair : query.split("&")) {
                String[] entry = pair.split("=", 2);
                String key = java.net.URLDecoder.decode(entry[0], "UTF-8");
                if (params.containsKey(key)) return Optional.empty();
                params.put(key, java.net.URLDecoder.decode(entry.length == 2 ? entry[1] : "", "UTF-8"));
            }
            if (expectedState != null && !expectedState.equals(params.get("state"))) return Optional.empty();
            String code = params.get("code");
            return code == null || code.isEmpty() ? Optional.empty() : Optional.of(code);
        } catch (IllegalArgumentException | java.io.UnsupportedEncodingException ex) {
            return Optional.empty();
        }
    }
}
