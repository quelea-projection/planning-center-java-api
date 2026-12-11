package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds JSON:API item-note documents. */
public final class ItemNoteWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private ItemNoteWrite() { }

    /** On creation categoryId is required; an existing note cannot change category. */
    public static RequestBody content(String id, String content, String categoryId) {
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
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
