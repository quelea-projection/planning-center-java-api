package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import okhttp3.MediaType;
import okhttp3.RequestBody;

public final class PlanTemplateWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private PlanTemplateWrite() { }

    public static RequestBody name(String id, String name) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "PlanTemplate");
        if (id != null) data.put("id", id);
        data.putObject("attributes").put("name", name);
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
