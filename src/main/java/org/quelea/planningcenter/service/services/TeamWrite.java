package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds a JSON:API team creation document from assignable attributes and relationships. */
public final class TeamWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private TeamWrite() { }

    /**
     * Builds a creation document without relationships.
     * @param attributes non-null team attributes
     * @return a JSON:API request body
     * @throws NullPointerException if {@code attributes} is null
     */
    public static ApiRequestBody document(ObjectNode attributes) {
        return document(attributes, null);
    }

    /**
     * Builds a team creation document. Relationships may include a
     * {@code service_types} data array.
     * @param attributes non-null team attributes
     * @param relationships relationship object, or null to omit it
     * @return a JSON:API request body
     * @throws NullPointerException if {@code attributes} is null
     */
    public static ApiRequestBody document(ObjectNode attributes, ObjectNode relationships) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "Team");
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        if (relationships != null) data.set("relationships", relationships);
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
