package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a JSON:API Services text setting document using the supplied assignable attributes. */
public final class TextSettingWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private TextSettingWrite() { }

    /**
     * Builds a JSON:API document using the supplied attributes.
     *
     * @param id resource ID for an update, or {@code null} to omit the ID
     * @param attributes non-null object containing the attributes to send
     * @return a request body with the JSON:API media type
     * @throws NullPointerException if {@code attributes} is null
     */
    public static RequestBody document(String id, ObjectNode attributes) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "TextSetting");
        if (id != null) data.put("id", id);
        data.set("attributes", java.util.Objects.requireNonNull(attributes, "attributes"));
        ObjectNode root = MAPPER.createObjectNode(); root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
