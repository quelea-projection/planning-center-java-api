package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a request that replaces all tags assigned to a Services resource. */
public final class TagAssignment {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private TagAssignment() { }

    /** Pass the complete desired set of tag IDs; an empty iterable clears all tags. */
    public static RequestBody document(Iterable<String> tagIds) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "TagAssignment");
        data.putObject("attributes");
        ArrayNode tags = data.putObject("relationships").putObject("tags").putArray("data");
        for (String id : Objects.requireNonNull(tagIds, "tagIds")) {
            ObjectNode tag = tags.addObject();
            tag.put("type", "Tag");
            tag.put("id", Objects.requireNonNull(id, "tag id"));
        }
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
