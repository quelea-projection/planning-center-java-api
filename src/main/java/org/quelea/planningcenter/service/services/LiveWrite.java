package org.quelea.planningcenter.service.services;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;
/** Builds a JSON:API Live resource document. */
public final class LiveWrite {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private LiveWrite() { }
    public static RequestBody document(String id, ObjectNode attributes) {
        ObjectNode root = MAPPER.createObjectNode();
        ObjectNode data = root.putObject("data");
        data.put("type", "Live");
        if (id != null) data.put("id", id);
        data.set("attributes", Objects.requireNonNull(attributes, "attributes"));
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
