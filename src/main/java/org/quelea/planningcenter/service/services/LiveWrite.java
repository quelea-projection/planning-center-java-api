package org.quelea.planningcenter.service.services;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;
/** Builds a JSON:API Live resource document. */
public final class LiveWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private LiveWrite() { }
    /**
     * Builds a JSON:API document using the supplied attributes.
     *
     * @param id resource ID for an update, or {@code null} to omit the ID
     * @param attributes non-null object containing the attributes to send
     * @return a request body with the JSON:API media type
     * @throws NullPointerException if {@code attributes} is null
     */
    public static ApiRequestBody document(String id, ObjectNode attributes) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "Live");
        if (id != null) data.put("id", id);
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
