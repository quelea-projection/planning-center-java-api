package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a JSON:API custom-slide document from assignable attributes. */
public final class CustomSlideWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private CustomSlideWrite() { }

    public static RequestBody document(String id, ObjectNode attributes) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "CustomSlide");
        if (id != null) data.put("id", id);
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
