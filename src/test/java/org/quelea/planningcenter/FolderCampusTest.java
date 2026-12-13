package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Campus;
import org.quelea.planningcenter.model.services.Folder;
import org.quelea.planningcenter.model.services.ServiceType;
import org.quelea.planningcenter.model.services.TimePreferenceOption;
import static org.junit.jupiter.api.Assertions.*;

class FolderCampusTest {
    @Test void decodesCampusAndAncestorLinkages() {
        String json = "{\"data\":{\"type\":\"Folder\",\"id\":\"3\",\"attributes\":{\"name\":\"Main\"},\"relationships\":{\"campus\":{\"data\":{\"type\":\"Campus\",\"id\":\"7\"}},\"ancestors\":{\"data\":{\"type\":\"Folder\",\"id\":\"1\"}}}}}";
        ResourceConverter converter = new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Folder.class, ServiceType.class, TimePreferenceOption.class);
        Folder folder = converter.readDocument(json.getBytes(StandardCharsets.UTF_8), Folder.class).get();
        assertEquals("7", folder.getCampus().getId());
        assertEquals("1", folder.getAncestors().get(0).getId());
        Folder replacement = new Folder(); replacement.setId("2");
        folder.setAncestors(java.util.Collections.singletonList(replacement));
        assertEquals("2", folder.getAncestors().get(0).getId());
    }
    @Test void supportsMissingCampusLinkage() {
        String json = "{\"data\":{\"type\":\"Folder\",\"id\":\"3\",\"attributes\":{\"name\":\"Main\"},\"relationships\":{\"campus\":{\"data\":null}}}}";
        ResourceConverter converter = new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Folder.class, ServiceType.class, TimePreferenceOption.class);
        assertNull(converter.readDocument(json.getBytes(StandardCharsets.UTF_8), Folder.class).get().getCampus());
    }
}
