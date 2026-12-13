package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds the autoschedule action body shown in the Services Plan reference. */
public final class PlanAutoschedule {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanAutoschedule() { }

    /**
     * Builds an autoschedule request using the published Plan example. Its
     * singular {@code relationship} key differs from JSON:API; server behavior
     * has not been verified, and callers can supply a different raw body.
     * @param teamId numeric Services team ID
     * @return a JSON:API media-type request body
     */
    public static ApiRequestBody document(long teamId) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "Autoschedule");
        data.putObject("attributes");
        ObjectNode team = data.putObject("relationship").putObject("team").putObject("data");
        team.put("id", teamId);
        team.put("type", "Team");
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
