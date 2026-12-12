package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds JSON:API plan-note documents. */
public final class PlanNoteWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanNoteWrite() { }

    /**
     * Builds a note document. The API requires a category for creation.
     * @param id note ID, or null to omit it for creation
     * @param content note content
     * @param categoryId category ID, or null to omit the relationship
     * @return a JSON:API request body
     */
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
