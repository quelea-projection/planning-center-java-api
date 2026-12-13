package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;

/** Builds a JSON:API email template document. */
public final class EmailTemplateWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private EmailTemplateWrite() { }

    /**
     * Builds a template document. Creation accepts {@code html_body},
     * {@code subject} and {@code kind}; update accepts {@code html_body} and
     * {@code subject}.
     * @param id template ID for an update, or null to omit it
     * @param attributes non-null attributes to send
     * @return a JSON:API request body
     * @throws NullPointerException if attributes is null
     */
    public static ApiRequestBody document(String id, ObjectNode attributes) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "EmailTemplate");
        if (id != null) data.put("id", id);
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }

    /**
     * Builds the render action body for a person and output format.
     * @param personId Services person ID
     * @param format either {@code html} or {@code text}
     * @return a JSON:API request body
     * @throws NullPointerException if personId is null
     * @throws IllegalArgumentException if format is not supported
     */
    public static ApiRequestBody render(String personId, String format) {
        Objects.requireNonNull(personId, "personId");
        if (!"html".equals(format) && !"text".equals(format)) {
            throw new IllegalArgumentException("format must be html or text");
        }
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.putObject("attributes").put("format", format);
        ObjectNode person = data.putObject("relationships").putObject("person").putObject("data");
        person.put("type", "Person");
        person.put("id", personId);
        return ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
    }
}
