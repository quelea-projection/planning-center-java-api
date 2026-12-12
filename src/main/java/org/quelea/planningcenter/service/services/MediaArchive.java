package org.quelea.planningcenter.service.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/** Builds a scheduled media archive action document. */
public final class MediaArchive {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private MediaArchive() { }

    /**
     * Builds a scheduled archive request.
     * @param time non-null ISO 8601 date-time accepted by the Services API
     * @return a JSON:API request body
     * @throws NullPointerException if time is null
     */
    public static RequestBody at(String time) {
        ObjectNode data = MAPPER.createObjectNode();
        data.put("type", "MediaArchive");
        data.putObject("attributes").put("time", Objects.requireNonNull(time, "time"));
        ObjectNode root = MAPPER.createObjectNode();
        root.set("data", data);
        return RequestBody.create(root.toString(), MediaType.get("application/vnd.api+json"));
    }
}
