package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds the autoschedule action body shown in the Services Plan reference. */
public final class PlanAutoschedule {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanAutoschedule() { }

    /** Uses the vertex example, whose singular relationship key differs from JSON:API; verify with the server. */
    public static RequestBody document(long teamId) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "Autoschedule");
        data.putObject("attributes");
        ObjectNode team = data.putObject("relationship").putObject("team").putObject("data");
        team.put("id", teamId);
        team.put("type", "Team");
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
