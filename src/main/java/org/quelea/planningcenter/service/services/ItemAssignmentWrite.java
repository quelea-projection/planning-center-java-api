package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds a document for assigning a person or team position to an item. */
public final class ItemAssignmentWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private ItemAssignmentWrite() { }

    /**
     * Builds a document assigning a person or team position to an item.
     *
     * @param assignableType either {@code Person} or {@code TeamPosition}
     * @param assignableId the ID of the person or team position
     * @return a JSON:API request body
     * @throws IllegalArgumentException if the type is not supported
     * @throws NullPointerException if {@code assignableId} is null
     */
    public static ApiRequestBody document(String assignableType, String assignableId) {
        if (!"Person".equals(assignableType) && !"TeamPosition".equals(assignableType)) {
            throw new IllegalArgumentException("assignableType must be Person or TeamPosition");
        }
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "ItemAssignment");
        ObjectNode attributes = data.putObject("attributes");
        attributes.put("assignable_type", assignableType);
        attributes.put("assignable_id", Objects.requireNonNull(assignableId, "assignableId"));
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
