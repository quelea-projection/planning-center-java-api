package org.quelea.planningcenter.service.services;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;
/** Builds a JSON:API assignment document using documented assignable attributes. */
public final class PersonTeamPositionAssignmentWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PersonTeamPositionAssignmentWrite() { }
    /**
     * Builds a JSON:API document using the supplied attributes.
     *
     * @param id resource ID for an update, or {@code null} to omit the ID
     * @param attributes non-null object containing the attributes to send
     * @return a request body with the JSON:API media type
     * @throws NullPointerException if {@code attributes} is null
     */
    public static ApiRequestBody document(String id, ObjectNode attributes) {
        return document(id, attributes, null);
    }
    /**
     * Builds an assignment document with optional relationship linkage.
     * @param id assignment ID, or null to omit it
     * @param attributes non-null assignable attributes
     * @param relationships relationship object, or null to omit it; may contain person or team_position linkage
     * @return a JSON:API request body
     * @throws NullPointerException if {@code attributes} is null
     */
    public static ApiRequestBody document(String id, ObjectNode attributes, ObjectNode relationships) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "PersonTeamPositionAssignment");
        if (id != null) data.put("id", id);
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        if (relationships != null) data.set("relationships", relationships);
        ObjectNode root = MAPPER.createObjectNode(); root.set("data", data);
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
