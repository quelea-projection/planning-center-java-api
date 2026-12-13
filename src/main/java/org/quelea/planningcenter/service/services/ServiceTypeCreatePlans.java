package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds the create_plans action document described by Planning Center staff. */
public final class ServiceTypeCreatePlans {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private ServiceTypeCreatePlans() { }

    /**
     * Builds an action document with caller-supplied attributes. Template IDs are
     * applied in iteration order. Pass null to omit either relationship; an empty
     * template iterable explicitly sends an empty array.
     *
     * @param attributes non-null plan attributes to send
     * @param planId plan to copy, or null to omit the plan relationship
     * @param templateIds template IDs in application order, or null to omit the relationship
     * @return an action request body with the JSON:API media type
     * @throws NullPointerException if attributes or a template ID is null
     * @see <a href="https://github.com/planningcenter/developers/issues/1256#issuecomment-2575791423">Planning Center staff example</a>
     * @see <a href="https://github.com/planningcenter/developers/issues/1256#issuecomment-2578577514">Template ordering clarification</a>
     */
    public static ApiRequestBody document(ObjectNode attributes, String planId, Iterable<String> templateIds) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "plan");
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        ObjectNode relationships = data.putObject("relationships");
        if (templateIds != null) {
            ArrayNode templates = relationships.putObject("template").putArray("data");
            for (String templateId : templateIds) {
                ObjectNode template = templates.addObject();
                template.put("type", "PlanTemplate");
                template.put("id", Objects.requireNonNull(templateId, "templateId"));
            }
        }
        if (planId != null) {
            ObjectNode plan = relationships.putObject("plan").putObject("data");
            plan.put("type", "Plan");
            plan.put("id", planId);
        }
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
