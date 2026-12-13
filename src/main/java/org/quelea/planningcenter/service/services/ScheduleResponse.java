package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** JSON:API bodies for responding to a schedule request. */
public final class ScheduleResponse {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final ApiMediaType JSON = ApiMediaType.get("application/vnd.api+json");
    private ScheduleResponse() { }

    /** Builds an accept-all request body.
     * @return a JSON:API media-type request body
     */
    public static ApiRequestBody acceptAll() { return ApiRequestBody.create("{}", JSON); }

    /**
     * Accepts the schedule while declining the listed plan times. Replacement fields are optional;
     * replacementId is the proposed person's account_center_id, not necessarily their Services ID.
     * @param reason optional explanation
     * @param declinedTimeIds non-null IDs of plan times to decline, with no null elements
     * @param replacementId optional proposed person's account_center_id
     * @param replacementConfirmed optional confirmation flag
     * @return a JSON:API request body
     * @throws NullPointerException if declinedTimeIds or one of its IDs is null
     */
    public static ApiRequestBody acceptPartial(String reason, Iterable<String> declinedTimeIds,
                                            String replacementId, Boolean replacementConfirmed) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data"); data.put("type", "ScheduleAccept");
        ObjectNode attributes = data.putObject("attributes");
        if (reason != null) attributes.put("reason", reason);
        addReplacement(attributes, replacementId, replacementConfirmed);
        ArrayNode times = data.putObject("relationships").putObject("declined_plan_times").putArray("data");
        for (String id : Objects.requireNonNull(declinedTimeIds, "declinedTimeIds")) {
            ObjectNode time = times.addObject(); time.put("type", "PlanTime");
            time.put("id", Objects.requireNonNull(id, "declined plan time id"));
        }
        return ApiRequestBody.create(root.toString(), JSON);
    }

    /**
     * Declines every time. Optional replacementId is the proposed person's account_center_id;
     * the API does not validate that the replacement is eligible.
     * @param reason non-null reason for declining
     * @param replacementId optional proposed person's account_center_id
     * @param replacementConfirmed optional confirmation flag
     * @return a JSON:API request body
     * @throws NullPointerException if reason is null
     */
    public static ApiRequestBody decline(String reason, String replacementId, Boolean replacementConfirmed) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data"); data.put("type", "ScheduleDecline");
        ObjectNode attributes = data.putObject("attributes");
        attributes.put("reason", Objects.requireNonNull(reason, "reason"));
        addReplacement(attributes, replacementId, replacementConfirmed);
        data.putNull("relationships");
        return ApiRequestBody.create(root.toString(), JSON);
    }

    private static void addReplacement(ObjectNode attributes, String id, Boolean confirmed) {
        if (id != null) attributes.put("replacement_id", id);
        if (confirmed != null) attributes.put("replacement_confirmed", confirmed);
    }
}
