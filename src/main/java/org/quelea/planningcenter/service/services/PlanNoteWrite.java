package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.RequestBody;

public final class PlanNoteWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanNoteWrite() { }

    /** Builds a JSON:API document. Category is required by the API for creation. */
    public static RequestBody content(String id, String content, String categoryId) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "PlanNote");
        if (id != null) data.put("id", id);
        data.putObject("attributes").put("content", content);
        if (categoryId != null) {
            ObjectNode category = data.putObject("relationships").putObject("plan_note_category").putObject("data");
            category.put("type", "PlanNoteCategory"); category.put("id", categoryId);
        }
        ObjectNode root = MAPPER.createObjectNode(); root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
