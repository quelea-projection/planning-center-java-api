package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a JSON:API arrangement document using the supplied assignable attributes. */
public final class ArrangementWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private ArrangementWrite() { }

    public static RequestBody document(String id, ObjectNode attributes) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "Arrangement");
        if (id != null) data.put("id", id);
        data.set("attributes", java.util.Objects.requireNonNull(attributes, "attributes"));
        ObjectNode root = MAPPER.createObjectNode(); root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
