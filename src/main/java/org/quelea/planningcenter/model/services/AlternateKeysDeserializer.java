package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Preserves structured alternate keys as JSON strings while retaining the existing list API. */
public class AlternateKeysDeserializer extends JsonDeserializer<List<String>> {

    /** Creates a deserializer. */
    public AlternateKeysDeserializer() { }
    @Override
    public List<String> deserialize(JsonParser parser, DeserializationContext context) throws IOException {
        JsonNode value = parser.getCodec().readTree(parser);
        List<String> keys = new ArrayList<>();
        if (value.isArray()) {
            for (JsonNode entry : value) {
                if (entry.isTextual()) keys.add(entry.textValue());
                else if (entry.isObject()) keys.add(entry.toString());
                else throw JsonMappingException.from(parser, "Invalid alternate key entry");
            }
        } else if (value.isTextual()) {
            keys.add(value.textValue());
        } else {
            throw JsonMappingException.from(parser, "Invalid alternate_keys value");
        }
        return keys;
    }
}
