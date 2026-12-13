package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;
import java.util.List;
import java.util.Objects;

/**
 * Builds the body for the plan and plan-template item reorder actions.
 *
 * <p>Supply item IDs in the order the server should apply. For example:</p>
 * <pre>{@code
 * ApiRequestBody body = PlanItemReorder.sequence(Arrays.asList("5", "1", "3"));
 * ApiCall<Void> call = client.services().serviceType(serviceTypeId)
 *         .plan(planId).api().reorderItems(body);
 * }</pre>
 * <p>The example constructs an HTTP call; execute or enqueue it to send the
 * request, then check its HTTP status. The documented success response is 204
 * with no body. IDs are sent in the order supplied, without sorting.</p>
 * @see PlanService#reorderItems(ApiRequestBody)
 * @see PlanTemplateService#reorderItems(ApiRequestBody)
 */
public final class PlanItemReorder {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanItemReorder() { }

    /**
     * Builds a reorder request containing item IDs in their desired order.
     * @param itemIds ordered item IDs, with no null elements
     * @return a JSON:API request body
     * @throws NullPointerException if the list or an ID is null
     */
    public static ApiRequestBody sequence(List<String> itemIds) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "PlanItemReorder");
        ArrayNode sequence = data.putObject("attributes").putArray("sequence");
        for (String id : itemIds) sequence.add(Objects.requireNonNull(id, "item id"));
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
