package org.quelea.planningcenter.http;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/** A buffered HTTP response body. */
public final class ApiResponseBody implements AutoCloseable {
    private final byte[] content;
    private final String contentType;

    /**
     * Creates a response body from buffered bytes.
     * @param content response bytes
     */
    public ApiResponseBody(byte[] content) { this(content, null); }

    /**
     * Creates a response body with its content type.
     * @param content response bytes
     * @param contentType HTTP content type, or null when absent
     */
    public ApiResponseBody(byte[] content, String contentType) {
        this.content = content.clone(); this.contentType = contentType;
    }

    /** Returns a copy of the response bytes.
     * @return a copy of the response bytes */
    public byte[] bytes() { return content.clone(); }

    /**
     * Decodes the response using its byte-order mark or content-type charset,
     * falling back to UTF-8.
     * @return decoded response text
     */
    public String string() {
        Charset charset=StandardCharsets.UTF_8;
        int offset=0;
        if (content.length>=4 && content[0]==0 && content[1]==0 && (content[2]&255)==254 && (content[3]&255)==255) {
            charset=Charset.forName("UTF-32BE"); offset=4;
        } else if (content.length>=4 && (content[0]&255)==255 && (content[1]&255)==254 && content[2]==0 && content[3]==0) {
            charset=Charset.forName("UTF-32LE"); offset=4;
        } else if (content.length>=3 && (content[0]&255)==239 && (content[1]&255)==187 && (content[2]&255)==191) {
            offset=3;
        } else if (content.length>=2 && (content[0]&255)==254 && (content[1]&255)==255) {
            charset=StandardCharsets.UTF_16BE; offset=2;
        } else if (content.length>=2 && (content[0]&255)==255 && (content[1]&255)==254) {
            charset=StandardCharsets.UTF_16LE; offset=2;
        } else if (contentType!=null) {
            for (String part:contentType.split(";")) {
                String[] item=part.trim().split("=",2);
                if (item.length==2 && item[0].trim().equalsIgnoreCase("charset")) {
                    String value=item[1].trim();
                    if (value.length()>1 && value.startsWith("\"") && value.endsWith("\"")) value=value.substring(1,value.length()-1);
                    try { charset=Charset.forName(value); } catch (IllegalArgumentException ignored) { charset=StandardCharsets.UTF_8; }
                    break;
                }
            }
        }
        return new String(content,offset,content.length-offset,charset);
    }

    /** Returns a new stream over the buffered content.
     * @return a new stream over the buffered content */
    public InputStream byteStream() { return new ByteArrayInputStream(content); }

    /** Closes this buffered body; no network resource is held. */
    @Override public void close() { }
}
