package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a JSON:API document from the supplied attributes. */
public final class SplitTeamRehearsalAssignmentWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private SplitTeamRehearsalAssignmentWrite() { }

    /**
     * Builds a JSON:API assignment document. Setting
     * {@code schedule_special_service_times} clears per-time choices.
     *
     * @param id resource ID for an update, or null to omit it
     * @param attributes non-null attributes to send
     * @return a request body with the JSON:API media type
     * @throws NullPointerException if {@code attributes} is null
     */
    public static RequestBody document(String id, ObjectNode attributes) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "SplitTeamRehearsalAssignment");
        if (id != null) data.put("id", id);
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
