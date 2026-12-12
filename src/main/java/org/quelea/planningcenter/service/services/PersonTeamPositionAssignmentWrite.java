package org.quelea.planningcenter.service.services;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;
/** Builds a JSON:API assignment document using documented assignable attributes. */
public final class PersonTeamPositionAssignmentWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PersonTeamPositionAssignmentWrite() { }
    public static RequestBody document(String id, ObjectNode attributes) {
        return document(id, attributes, null);
    }
    /** Relationships can include person or team_position linkage. */
    public static RequestBody document(String id, ObjectNode attributes, ObjectNode relationships) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "PersonTeamPositionAssignment");
        if (id != null) data.put("id", id);
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        if (relationships != null) data.set("relationships", relationships);
        ObjectNode root = MAPPER.createObjectNode(); root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
