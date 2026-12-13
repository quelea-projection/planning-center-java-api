package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds person service-type collapse and expand action documents. */
public final class ServiceTypeVisibility {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private ServiceTypeVisibility() { }

    /**
     * Builds the collapse service-types action body.
     * @param serviceTypeIds IDs to include in the action, with no null elements
     * @return a JSON:API request body
     * @throws NullPointerException if the iterable or an ID is null
     */
    public static ApiRequestBody collapse(Iterable<String> serviceTypeIds) {
        return document("CollapseServiceTypes", serviceTypeIds);
    }

    /**
     * Builds the expand service-types action body.
     * @param serviceTypeIds IDs to include in the action, with no null elements
     * @return a JSON:API request body
     * @throws NullPointerException if the iterable or an ID is null
     */
    public static ApiRequestBody expand(Iterable<String> serviceTypeIds) {
        return document("ExpandServiceTypes", serviceTypeIds);
    }

    private static ApiRequestBody document(String type, Iterable<String> serviceTypeIds) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", type);
        data.putObject("attributes");
        ArrayNode entries = data.putObject("relationships").putObject("service_type").putArray("data");
        for (String id : Objects.requireNonNull(serviceTypeIds, "serviceTypeIds")) {
            ObjectNode entry = entries.addObject();
            entry.put("type", "ServiceType");
            entry.put("id", Objects.requireNonNull(id, "service type id"));
        }
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
