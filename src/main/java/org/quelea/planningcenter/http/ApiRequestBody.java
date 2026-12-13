package org.quelea.planningcenter.http;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.http.HttpRequest;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

/** An HTTP request body backed by immutable bytes or a file read on execution. */
public final class ApiRequestBody {
    private final BodySource source;
    private final ApiMediaType contentType;

    private ApiRequestBody(byte[] bytes, ApiMediaType contentType) {
        this(new ByteSource(Objects.requireNonNull(bytes, "bytes")), contentType);
    }

    private ApiRequestBody(BodySource source, ApiMediaType contentType) {
        this.source = source;
        this.contentType = contentType;
    }

    /**
     * Encodes text as UTF-8.
     * @param text body text
     * @param contentType media type, or null to omit it
     * @return immutable request body
     */
    public static ApiRequestBody create(String text, ApiMediaType contentType) {
        return new ApiRequestBody(Objects.requireNonNull(text, "text").getBytes(StandardCharsets.UTF_8), contentType);
    }

    /**
     * Copies a byte array into a request body.
     * @param bytes body bytes
     * @param contentType media type, or null to omit it
     * @return immutable request body
     */
    public static ApiRequestBody create(byte[] bytes, ApiMediaType contentType) { return new ApiRequestBody(bytes, contentType); }

    /**
     * Creates a file-backed body. The file is opened when the call is executed,
     * so callers must keep it available until the request completes.
     * @param path file to stream
     * @param contentType media type, or null to omit it
     * @return file-backed request body
     */
    public static ApiRequestBody fromFile(Path path, ApiMediaType contentType) {
        return new ApiRequestBody(new FileSource(Objects.requireNonNull(path, "path")), contentType);
    }

    /**
     * Creates a multipart form with one file part named {@code file}.
     * @param filename filename for the form part
     * @param file file contents and optional content type
     * @return multipart request body
     */
    public static ApiRequestBody multipartFile(String filename, ApiRequestBody file) {
        Objects.requireNonNull(filename, "filename");
        Objects.requireNonNull(file, "file");
        String boundary = "pco-" + java.util.UUID.randomUUID();
        String safeName = filename.replace("\r", "%0D").replace("\n", "%0A")
                .replace("\"", "%22").replace("\\", "%5C");
        String head = "--" + boundary + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\""
                + safeName + "\"\r\n" + (file.contentType == null ? "" : "Content-Type: " + file.contentType + "\r\n") + "\r\n";
        byte[] prefix = head.getBytes(StandardCharsets.UTF_8);
        byte[] suffix = ("\r\n--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8);
        return new ApiRequestBody(new MultipartSource(prefix, file.source, suffix),
                ApiMediaType.get("multipart/form-data; boundary=" + boundary));
    }

    /**
     * Reads a copy of the entire body. For file-backed bodies this loads the
     * file into memory; sending a request streams the file instead.
     * @return a copy of the body bytes
     * @throws UncheckedIOException if a file cannot be read
     */
    public byte[] bytes() {
        try { return source.bytes(); }
        catch (IOException ex) { throw new UncheckedIOException(ex); }
    }

    HttpRequest.BodyPublisher publisher() throws IOException { return source.publisher(); }

    /** Returns media type, or null when unspecified.
     * @return media type, or null when unspecified */
    public ApiMediaType contentType() { return contentType; }

    private interface BodySource {
        byte[] bytes() throws IOException;
        HttpRequest.BodyPublisher publisher() throws IOException;
    }

    private static final class ByteSource implements BodySource {
        private final byte[] data;
        private ByteSource(byte[] data) { this.data = data.clone(); }
        @Override public byte[] bytes() { return data.clone(); }
        @Override public HttpRequest.BodyPublisher publisher() { return HttpRequest.BodyPublishers.ofByteArray(data); }
    }

    private static final class FileSource implements BodySource {
        private final Path path;
        private FileSource(Path path) { this.path = path; }
        @Override public byte[] bytes() throws IOException { return Files.readAllBytes(path); }
        @Override public HttpRequest.BodyPublisher publisher() throws IOException { return HttpRequest.BodyPublishers.ofFile(path); }
    }

    private static final class MultipartSource implements BodySource {
        private final byte[] prefix;
        private final BodySource file;
        private final byte[] suffix;
        private MultipartSource(byte[] prefix, BodySource file, byte[] suffix) {
            this.prefix = prefix; this.file = file; this.suffix = suffix;
        }
        @Override public byte[] bytes() throws IOException {
            byte[] content = file.bytes();
            byte[] result = new byte[prefix.length + content.length + suffix.length];
            System.arraycopy(prefix, 0, result, 0, prefix.length);
            System.arraycopy(content, 0, result, prefix.length, content.length);
            System.arraycopy(suffix, 0, result, prefix.length + content.length, suffix.length);
            return result;
        }
        @Override public HttpRequest.BodyPublisher publisher() throws IOException {
            return HttpRequest.BodyPublishers.concat(HttpRequest.BodyPublishers.ofByteArray(prefix),
                    file.publisher(), HttpRequest.BodyPublishers.ofByteArray(suffix));
        }
    }
}
