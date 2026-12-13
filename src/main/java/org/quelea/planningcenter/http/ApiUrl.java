package org.quelea.planningcenter.http;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

/** An HTTP or HTTPS URL used by a Planning Center request. */
public final class ApiUrl {
    private final URI uri;

    private ApiUrl(URI uri) {
        this.uri = Objects.requireNonNull(uri, "uri");
        if (!("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme())) || uri.getHost() == null) {
            throw new IllegalArgumentException("An absolute HTTP URL is required");
        }
    }

    /**
     * Parses an absolute HTTP URL.
     * @param url URL text
     * @return parsed URL
     */
    public static ApiUrl get(String url) { return new ApiUrl(URI.create(url)); }

    /**
     * Wraps an absolute HTTP URI.
     * @param uri HTTP URI
     * @return parsed URL
     */
    public static ApiUrl get(URI uri) { return new ApiUrl(uri); }

    /**
     * Resolves a relative reference against this URL.
     * @param reference URL reference
     * @return resolved URL, or null if it is not a valid HTTP URL
     */
    public ApiUrl resolve(String reference) {
        try { return new ApiUrl(uri.resolve(reference)); }
        catch (IllegalArgumentException | NullPointerException ex) { return null; }
    }

    /**
     * Starts a builder at the resolved reference.
     * @param reference URL reference
     * @return builder, or null when the reference is invalid
     */
    public Builder newBuilder(String reference) {
        ApiUrl resolved = resolve(reference);
        return resolved == null ? null : new Builder(resolved);
    }

    /** Returns scheme in the URL.
     * @return scheme in the URL */
    public String scheme() { return uri.getScheme().toLowerCase(java.util.Locale.ROOT); }
    /** Returns host in the URL.
     * @return host in the URL */
    public String host() { return uri.getHost().toLowerCase(java.util.Locale.ROOT); }
    /** Returns explicit or default HTTP port.
     * @return explicit or default HTTP port */
    public int port() { return uri.getPort() >= 0 ? uri.getPort() : "https".equals(scheme()) ? 443 : 80; }
    /** Returns username, or an empty string when absent.
     * @return username, or an empty string when absent */
    public String username() {
        String info=uri.getRawUserInfo(); return info == null ? "" : info.split(":", 2)[0];
    }
    /** Returns password, or an empty string when absent.
     * @return password, or an empty string when absent */
    public String password() {
        String info=uri.getRawUserInfo(); if (info == null) return "";
        String[] parts=info.split(":", 2); return parts.length == 2 ? parts[1] : "";
    }
    /** Returns encoded path.
     * @return encoded path */
    public String encodedPath() { return uri.getRawPath().isEmpty() ? "/" : uri.getRawPath(); }
    /** Returns underlying immutable URI.
     * @return underlying immutable URI */
    public URI uri() { return uri; }

    /**
     * Returns the first decoded value of a query parameter.
     * @param name parameter name
     * @return decoded value, or null if absent
     */
    public String queryParameter(String name) {
        java.util.List<String> values=queryParameterValues(name);
        return values.isEmpty() ? null : values.get(0);
    }

    /**
     * Returns all decoded values for a query parameter, in their original order.
     * @param name parameter name
     * @return immutable list of values, empty when absent
     */
    public java.util.List<String> queryParameterValues(String name) {
        String query=uri.getRawQuery(); if (query == null) return java.util.List.of();
        java.util.List<String> values=new java.util.ArrayList<>();
        for (String item:query.split("&")) {
            String[] parts=item.split("=",2);
            if (URLDecoder.decode(parts[0], StandardCharsets.UTF_8).equals(name))
                values.add(URLDecoder.decode(parts.length == 2 ? parts[1] : "", StandardCharsets.UTF_8));
        }
        return java.util.List.copyOf(values);
    }

    /** Returns complete URL.
     * @return complete URL */
    @Override public String toString() { return uri.toASCIIString(); }

    /**
     * Compares the underlying URI value.
     * @param other value to compare
     * @return whether both URLs have equal URI values
     */
    @Override public boolean equals(Object other) { return other instanceof ApiUrl && uri.equals(((ApiUrl) other).uri); }

    /** Returns hash of the underlying URI.
     * @return hash of the underlying URI */
    @Override public int hashCode() { return uri.hashCode(); }

    /** A builder for an already resolved URL. */
    public static final class Builder {
        private final ApiUrl url;
        private Builder(ApiUrl url) { this.url = url; }
        /** Returns resolved URL.
     * @return resolved URL */
        public ApiUrl build() { return url; }
    }
}
