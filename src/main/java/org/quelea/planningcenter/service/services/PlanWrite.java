package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/**
 * Builds JSON:API request bodies for creating or updating a Services plan.
 *
 * <p>Pass {@code null} for the ID when creating a plan; for updates pass the
 * ID of the plan being modified. The helper serializes only the attributes
 * supplied by the caller and does not validate whether the endpoint permits
 * them. For example, to prepare a title change:</p>
 * <pre>{@code
 * ObjectNode attributes = new ObjectMapper().createObjectNode();
 * attributes.put("title", "Evening service");
 * ApiRequestBody body = PlanWrite.document(planId, attributes);
 * ApiCall<JSONAPIDocument<Plan>> call = client.services()
 *         .serviceType(serviceTypeId).plan(planId).api().update(body);
 * }</pre>
 *
 * <p>This example uses Jackson's {@code ObjectMapper} and {@code ObjectNode},
 * the library's {@code ApiRequestBody}, the library's {@code ApiCall}, and this library's
 * {@code Plan} model. It constructs a call but does not execute it. See the
 * <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan">Plan reference</a>
 * for fields assignable to each operation.</p>
 * @see PlanService#update(ApiRequestBody)
 * @see PlansService#create(ApiRequestBody)
 */
public final class PlanWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanWrite() { }

    /**
     * Builds a JSON:API document using the supplied attributes.
     *
     * @param id resource ID for an update, or {@code null} to omit the ID
     * @param attributes non-null object containing the attributes to send
     * @return a request body with the JSON:API media type
     * @throws NullPointerException if {@code attributes} is null
     */
    public static ApiRequestBody document(String id, ObjectNode attributes) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "Plan");
        if (id != null) data.put("id", id);
        data.set("attributes", java.util.Objects.requireNonNull(attributes, "attributes"));
        ObjectNode root = MAPPER.createObjectNode(); root.set("data", data);
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
