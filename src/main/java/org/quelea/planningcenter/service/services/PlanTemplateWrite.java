package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds a JSON:API plan-template name document. */
public final class PlanTemplateWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanTemplateWrite() { }

    /**
     * Builds a document containing the template name.
     * @param id template ID, or null to omit it for creation
     * @param name value to send as the name attribute
     * @return a JSON:API request body
     */
    public static ApiRequestBody name(String id, String name) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "PlanTemplate");
        if (id != null) data.put("id", id);
        data.putObject("attributes").put("name", name);
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
