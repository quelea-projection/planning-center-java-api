package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Arrangement;
import org.quelea.planningcenter.model.services.Attachable;
import org.quelea.planningcenter.model.services.Attachment;
import org.quelea.planningcenter.model.services.Item;
import org.quelea.planningcenter.model.services.Key;
import org.quelea.planningcenter.model.services.Media;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.model.services.ServiceType;
import org.quelea.planningcenter.model.services.Song;
import static org.junit.jupiter.api.Assertions.*;

class AttachmentAttachableTest {
    @Test void decodesEveryDocumentedAttachableTypeFromLinkageAndIncludedData() throws Exception {
        ResourceConverter converter = new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()),
                Attachment.class, ServiceType.class, Plan.class, Item.class, Media.class, Song.class, Arrangement.class, Key.class);
        String[] types = {"ServiceType", "Plan", "Item", "Media", "Song", "Arrangement", "Key"};
        Class<?>[] classes = {ServiceType.class, Plan.class, Item.class, Media.class, Song.class, Arrangement.class, Key.class};
        String[] fields = {"name", "title", "title", "title", "title", "name", "name"};
        for (int i = 0; i < types.length; i++) {
            String relationship = "{\"type\":\"" + types[i] + "\",\"id\":\"7\"}";
            String data = "{\"type\":\"Attachment\",\"id\":\"2\",\"attributes\":{\"attachable_type\":\"" + types[i] + "\"},\"relationships\":{\"attachable\":{\"data\":" + relationship + "}}}";
            for (boolean include : new boolean[]{false, true}) {
                String included = include ? ",\"included\":[{\"type\":\"" + types[i] + "\",\"id\":\"7\",\"attributes\":{\"" + fields[i] + "\":\"Example\"}}]" : "";
                String json = "{\"data\":" + data + included + "}";
                Attachment attachment = converter.readDocument(json.getBytes(StandardCharsets.UTF_8), Attachment.class).get();
                Attachable linked = attachment.getAttachable();
                assertNotNull(linked, types[i]);
                assertEquals(classes[i], linked.getClass(), types[i]);
                assertEquals("7", linked.getId());
                assertEquals(types[i], attachment.getAttachableType());
                if (include) {
                    String getter = "get" + Character.toUpperCase(fields[i].charAt(0)) + fields[i].substring(1);
                    assertEquals("Example", classes[i].getMethod(getter).invoke(linked));
                }
            }
        }
    }

    @Test void leavesMissingAndNullRelationshipsUnset() {
        ResourceConverter converter = new ResourceConverter(new ObjectMapper(), Attachment.class,
                ServiceType.class, Plan.class, Item.class, Media.class, Song.class, Arrangement.class, Key.class);
        for (String relationships : new String[]{"", ",\"relationships\":{\"attachable\":{\"data\":null}}"}) {
            String json = "{\"data\":{\"type\":\"Attachment\",\"id\":\"2\",\"attributes\":{}" + relationships + "}}";
            assertNull(converter.readDocument(json.getBytes(StandardCharsets.UTF_8), Attachment.class).get().getAttachable());
        }
    }
}
