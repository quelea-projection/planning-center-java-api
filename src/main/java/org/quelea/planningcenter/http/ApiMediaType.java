package org.quelea.planningcenter.http;

import java.util.Objects;

/** A media type used for an HTTP request body. */
public final class ApiMediaType {
    private final String value;

    private ApiMediaType(String value) { this.value = value; }

    /**
     * Creates a media type from its HTTP header value.
     * @param value media type, for example {@code application/vnd.api+json}
     * @return media type value
     */
    public static ApiMediaType get(String value) { return new ApiMediaType(Objects.requireNonNull(value, "value")); }

    /** Returns HTTP header representation.
     * @return HTTP header representation */
    @Override public String toString() { return value; }
}
