package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a document for assigning a person or team position to an item. */
public final class ItemAssignmentWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private ItemAssignmentWrite() { }

    public static RequestBody document(String assignableType, String assignableId) {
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
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
