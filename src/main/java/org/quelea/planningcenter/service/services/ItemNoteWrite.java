package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds JSON:API item-note documents. */
public final class ItemNoteWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private ItemNoteWrite() { }

    /**
     * Builds a note document. Category is required for creation and cannot be
     * changed on an existing item note.
     * @param id existing note ID, or null for creation
     * @param content non-null note content
     * @param categoryId category ID for creation; null for an update
     * @return a JSON:API request body
     * @throws NullPointerException if content is null, or categoryId is null for creation
     * @throws IllegalArgumentException if categoryId is supplied for an update
     */
    public static ApiRequestBody content(String id, String content, String categoryId) {
        if (id == null) Objects.requireNonNull(categoryId, "categoryId");
        else if (categoryId != null) throw new IllegalArgumentException("Category cannot be changed on an existing item note");
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "ItemNote");
        if (id != null) data.put("id", id);
        data.putObject("attributes").put("content", Objects.requireNonNull(content, "content"));
        if (categoryId != null) {
            ObjectNode category = data.putObject("relationships").putObject("item_note_category").putObject("data");
            category.put("type", "ItemNoteCategory");
            category.put("id", categoryId);
        }
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
