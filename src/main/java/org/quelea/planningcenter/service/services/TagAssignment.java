package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds a request that replaces all tags assigned to a Services resource. */
public final class TagAssignment {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private TagAssignment() { }

    /**
     * Builds a replacement tag assignment. Pass the complete desired set;
     * an empty iterable clears all tags.
     * @param tagIds desired tag IDs, with no null elements
     * @return a JSON:API request body
     * @throws NullPointerException if the iterable or a tag ID is null
     */
    public static ApiRequestBody document(Iterable<String> tagIds) {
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
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
