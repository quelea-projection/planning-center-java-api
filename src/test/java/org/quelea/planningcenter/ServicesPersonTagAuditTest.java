package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.service.services.PersonWrite;
import static org.junit.jupiter.api.Assertions.*;

class ServicesPersonTagAuditTest {
    @Test void readsDocumentedPersonAttributesAndSupportsSparseFieldsAndIncludes() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            boolean group = path.contains("/tag_groups/") && !path.endsWith("/folder/");
            boolean folder = path.endsWith("/folder/");
            boolean tag = path.contains("/tags/");
            boolean list = path.endsWith("/people/");
            String type = group ? "TagGroup" : folder ? "Folder" : tag ? "Tag" : "Person";
            String attributes = group ? "{\"name\":\"Instrument\"}" : folder ? "{\"name\":\"Music\"}" : tag ? "{\"name\":\"Piano\"}" : "{\"first_name\":\"Alex\",\"archived\":true,\"archived_at\":\"2026-01-01T12:00:00Z\",\"can_search\":false,\"access_media_attachments\":true,\"preferred_app\":\"services\",\"preferred_max_plans_per_month\":4,\"onboardings\":[{\"name\":\"welcome\"}]}";
            String item = "{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":" + attributes + "}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Person p = c.services().people().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertEquals(Boolean.TRUE, p.getArchived());
            assertEquals(Instant.parse("2026-01-01T12:00:00Z"), p.getArchivedAt());
            assertEquals(Boolean.FALSE, p.getCanSearch());
            assertEquals(Boolean.TRUE, p.getAccessMediaAttachments());
            assertEquals("services", p.getPreferredApp());
            assertEquals(Integer.valueOf(4), p.getPreferredMaxPlansPerMonth());
            assertEquals("welcome", p.getOnboardings().get(0).get("name").asText());
            assertEquals("Alex", c.services().person("3").api().get(Collections.singletonMap("fields[Person]", "first_name")).execute().body().get().getFirstName());
            assertTrue(c.services().person("3").api().update(PersonWrite.document("3", new ObjectMapper().createObjectNode().put("preferred_app", "services")), Collections.singletonMap("include", "current_folder")).execute().isSuccessful());
            assertEquals("Instrument", c.services().tagGroup("3").api().get(Collections.singletonMap("include", "tags")).execute().body().get().getName());
            assertEquals("Piano", c.services().media("1").tag("3").api().get(Collections.singletonMap("fields[Tag]", "name")).execute().body().get().getName());
            assertEquals("Music", c.services().tagGroup("3").folder().api().get(Collections.singletonMap("fields[Folder]", "name")).execute().body().get().getName());
            assertEquals("GET /services/v2/people/?per_page=10", requests.get(0));
            assertEquals("GET /services/v2/people/3/?fields%5BPerson%5D=first_name", requests.get(1));
            assertEquals("PATCH /services/v2/people/3/?include=current_folder", requests.get(2));
            assertEquals("GET /services/v2/tag_groups/3/?include=tags", requests.get(3));
            assertEquals("GET /services/v2/media/1/tags/3/?fields%5BTag%5D=name", requests.get(4));
            assertEquals("GET /services/v2/tag_groups/3/folder/?fields%5BFolder%5D=name", requests.get(5));
        } finally { server.stop(0); }
    }
}
