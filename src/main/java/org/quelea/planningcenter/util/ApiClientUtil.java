package org.quelea.planningcenter.util;

import lombok.experimental.UtilityClass;
import org.quelea.planningcenter.http.ApiClient;
import java.util.Objects;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/** Helpers for deriving ApiClient clients with a different base path. */
@UtilityClass
public class ApiClientUtil {

    /**
     * Encodes a resource identifier as a single URL path segment.
     * @param identifier the unencoded resource identifier
     * @return an encoded segment
     * @throws NullPointerException if the identifier is null
     * @throws IllegalArgumentException if the identifier is empty or a dot segment
     */
    public String pathSegment(String identifier) {
        Objects.requireNonNull(identifier, "identifier");
        if (identifier.isEmpty() || identifier.equals(".") || identifier.equals("..")) {
            throw new IllegalArgumentException("Identifier must not be empty or a dot segment");
        }
        return URLEncoder.encode(identifier, StandardCharsets.UTF_8).replace("+", "%20");
    }

    /**
     * Creates an ApiClient client whose base URL resolves {@code toAppend} against
     * the supplied client's base URL. The original client is not modified; its
     * call factory, converters and other configuration are retained.
     *
     * <p>This uses URL reference resolution, rather than treating the argument
     * as a single encoded path segment. The resulting base URL must end in a
     * slash, as required by ApiClient.
     *
     * @param client the client to copy
     * @param toAppend the URL reference to resolve against its base URL
     * @return a client using the resolved base URL
     * @throws NullPointerException if either argument is null or the reference cannot be resolved
     * @throws IllegalArgumentException if the resulting URL is not a valid ApiClient base URL
     */
    public ApiClient appendPath(ApiClient client, String toAppend) {
        return client.newBuilder()
                .baseUrl(Objects.requireNonNull(client.baseUrl().newBuilder(toAppend)).build())
                .build();
    }

}
