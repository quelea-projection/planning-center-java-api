package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import java.util.List;
import java.util.Objects;

/**
 * Builds the body for the plan and plan-template item reorder actions.
 *
 * <p>Supply item IDs in the order the server should apply. For example:</p>
 * <pre>{@code
 * RequestBody body = PlanItemReorder.sequence(Arrays.asList("5", "1", "3"));
 * Call<Void> call = client.services().serviceType(serviceTypeId)
 *         .plan(planId).api().reorderItems(body);
 * }</pre>
 * <p>The example constructs a Retrofit call; execute or enqueue it to send the
 * request, then check its HTTP status. The documented success response is 204
 * with no body. IDs are sent in the order supplied, without sorting.</p>
 * @see PlanService#reorderItems(RequestBody)
 * @see PlanTemplateService#reorderItems(RequestBody)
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
    public static RequestBody sequence(List<String> itemIds) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "PlanItemReorder");
        ArrayNode sequence = data.putObject("attributes").putArray("sequence");
        for (String id : itemIds) sequence.add(Objects.requireNonNull(id, "item id"));
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
