package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Attachment;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.model.services.SkippedAttachment;
import static org.junit.jupiter.api.Assertions.*;

class SkippedAttachmentTest {
    @Test void decodesSkippedStateAndLinkedResources() {
        String json = "{\"data\":{\"type\":\"SkippedAttachment\",\"id\":\"3\",\"attributes\":{\"skipped\":true},\"relationships\":{\"person\":{\"data\":{\"type\":\"Person\",\"id\":\"4\"}},\"attachment\":{\"data\":{\"type\":\"Attachment\",\"id\":\"5\"}}}},\"included\":[{\"type\":\"Person\",\"id\":\"4\",\"attributes\":{\"first_name\":\"Alex\"}},{\"type\":\"Attachment\",\"id\":\"5\",\"attributes\":{\"filename\":\"chart.pdf\"}}]}";
        ResourceConverter converter = new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), SkippedAttachment.class, Person.class, Attachment.class);
        SkippedAttachment result = converter.readDocument(json.getBytes(StandardCharsets.UTF_8), SkippedAttachment.class).get();
        assertEquals(Boolean.TRUE, result.getSkipped());
        assertEquals("Alex", result.getPerson().getFirstName());
        assertEquals("chart.pdf", result.getAttachment().getFilename());
    }
}
