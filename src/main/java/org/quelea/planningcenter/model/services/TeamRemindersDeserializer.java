package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/** Accepts reminder arrays and the documented team-ID-to-days mapping. */
public class TeamRemindersDeserializer extends JsonDeserializer<List<Reminder>> {

    /** Creates a deserializer. */
    public TeamRemindersDeserializer() { }
    @Override public List<Reminder> deserialize(JsonParser parser, DeserializationContext context) throws IOException {
        ObjectCodec codec = parser.getCodec();
        JsonNode node = codec.readTree(parser);
        List<Reminder> reminders = new ArrayList<>();
        if (node.isArray()) {
            for (JsonNode element : node) reminders.add(codec.treeToValue(element, Reminder.class));
        } else if (node.isObject()) {
            Iterator<Map.Entry<String, JsonNode>> fields = node.fields();
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> field = fields.next();
                int teamId;
                try { teamId = Integer.parseInt(field.getKey()); }
                catch (NumberFormatException e) { throw JsonMappingException.from(parser, "Invalid reminder team ID: " + field.getKey(), e); }
                if (!field.getValue().canConvertToInt() || !field.getValue().isIntegralNumber()) {
                    throw JsonMappingException.from(parser, "Invalid reminder value for team " + field.getKey());
                }
                Reminder reminder = new Reminder();
                reminder.setTeamId(teamId);
                reminder.setValue(field.getValue().intValue());
                reminders.add(reminder);
            }
        } else {
            throw JsonMappingException.from(parser, "Team reminders must be an array or object");
        }
        return reminders;
    }
}
