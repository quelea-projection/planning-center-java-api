package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a JSON:API plan document using the supplied assignable attributes. */
public final class PlanWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanWrite() { }

    public static RequestBody document(String id, ObjectNode attributes) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "Plan");
        if (id != null) data.put("id", id);
        data.set("attributes", java.util.Objects.requireNonNull(attributes, "attributes"));
        ObjectNode root = MAPPER.createObjectNode(); root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
