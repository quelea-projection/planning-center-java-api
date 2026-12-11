package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a JSON:API email template document. */
public final class EmailTemplateWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private EmailTemplateWrite() { }

    /** Create accepts html_body, subject and kind; update accepts html_body and subject. */
    public static RequestBody document(String id, ObjectNode attributes) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "EmailTemplate");
        if (id != null) data.put("id", id);
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }

    /** Builds the documented render action body for a person and html or text format. */
    public static RequestBody render(String personId, String format) {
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
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
