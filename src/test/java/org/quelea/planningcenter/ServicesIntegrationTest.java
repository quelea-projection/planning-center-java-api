package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.path.services.OrganizationPath;
import org.quelea.planningcenter.http.ApiClient;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class ServicesIntegrationTest {
    private HttpServer server;
    private OrganizationPath services;
    private final AtomicReference<String> request = new AtomicReference<>();
    @BeforeEach void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            request.set(exchange.getRequestURI().toString());
            String body = "{\"data\":[{\"type\":\"Song\",\"id\":\"42\",\"attributes\":{\"title\":\"Amazing Grace\",\"hidden\":false}}],\"links\":{\"next\":\"http://example.com/next\"}}";
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/vnd.api+json");
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.close();
        });
        server.start();
        ApiClient retrofit = new ApiClient.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/services/v2/")
            .converter(new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Song.class, Plan.class, Item.class)).build();
        services = new OrganizationPath(retrofit);
    }
    @AfterEach void stop() { server.stop(0); }
    @Test void readsSongCollectionAndSendsPagination() throws Exception {
        Map<String, String> query = new HashMap<>();
        query.put("offset", "25"); query.put("per_page", "50");
        List<Song> songs = services.songs().api().get(query).execute().body().get();
        assertEquals(1, songs.size());
        assertEquals("42", songs.get(0).getId());
        assertEquals("Amazing Grace", songs.get(0).getTitle());
        assertTrue(request.get().startsWith("/services/v2/songs/"));
        assertTrue(request.get().contains("offset=25"));
        assertTrue(request.get().contains("per_page=50"));
    }
    @Test void nestedPathsRetainIdsAndIncludes() {
        String url = services.serviceType("12").plan("34").items().api().get().request().url().toString();
        assertTrue(url.contains("/services/v2/service_types/12/plans/34/items/"));
        assertTrue(url.contains("include=arrangement"));
        String item = services.serviceType("12").plan("34").item("56").api().get().request().url().toString();
        assertTrue(item.endsWith("/services/v2/service_types/12/plans/34/items/56/"));
    }
    @Test void compoundResponsePopulatesPlanTimes() {
        String json = "{\"data\":{\"type\":\"Plan\",\"id\":\"1\",\"attributes\":{},\"relationships\":{\"plan_times\":{\"data\":[{\"type\":\"PlanTime\",\"id\":\"2\"}]}}},\"included\":[{\"type\":\"PlanTime\",\"id\":\"2\",\"attributes\":{\"name\":\"Sunday\",\"starts_at\":\"2024-01-01T12:00:00Z\"}}]}";
        org.quelea.planningcenter.jsonapi.ResourceConverter converter = new org.quelea.planningcenter.jsonapi.ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Plan.class, PlanTime.class, Team.class, Person.class, Schedule.class, Contributor.class, Series.class, ServiceType.class, org.quelea.planningcenter.model.services.Folder.class, AttachmentType.class, TimePreferenceOption.class, PlanPerson.class);
        Plan plan = converter.readDocument(json.getBytes(StandardCharsets.UTF_8), Plan.class).get();
        assertEquals("Sunday", plan.getPlanTimes().get(0).getName());
        assertEquals(java.time.Instant.parse("2024-01-01T12:00:00Z"), plan.getPlanTimes().get(0).getStartsAt());
    }
    @Test void compoundItemIncludesNotesTimesMediaAndAttachment() throws Exception {
        ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
        com.fasterxml.jackson.databind.node.ObjectNode root = mapper.createObjectNode();
        com.fasterxml.jackson.databind.node.ObjectNode data = root.putObject("data"); data.put("type", "Item"); data.put("id", "1"); data.putObject("attributes");
        com.fasterxml.jackson.databind.node.ObjectNode rel = data.putObject("relationships");
        rel.putObject("item_notes").putArray("data").addObject().put("type", "ItemNote").put("id", "2");
        rel.putObject("item_times").putArray("data").addObject().put("type", "ItemTime").put("id", "3");
        rel.putObject("media").putObject("data").put("type", "Media").put("id", "4");
        rel.putObject("selected_attachment").putObject("data").put("type", "Attachment").put("id", "5");
        com.fasterxml.jackson.databind.node.ArrayNode included = root.putArray("included");
        com.fasterxml.jackson.databind.node.ObjectNode note = included.addObject(); note.put("type", "ItemNote"); note.put("id", "2"); note.putObject("attributes").put("content", "Sing softly").put("category_name", "Worship"); note.putObject("relationships").putObject("item_note_category").putObject("data").put("type", "ItemNoteCategory").put("id", "6");
        com.fasterxml.jackson.databind.node.ObjectNode category = included.addObject(); category.put("type", "ItemNoteCategory"); category.put("id", "6"); category.putObject("attributes").put("name", "Worship");
        com.fasterxml.jackson.databind.node.ObjectNode time = included.addObject(); time.put("type", "ItemTime"); time.put("id", "3"); time.putObject("attributes").put("length", 60);
        com.fasterxml.jackson.databind.node.ObjectNode media = included.addObject(); media.put("type", "Media"); media.put("id", "4"); media.putObject("attributes").put("title", "Background");
        com.fasterxml.jackson.databind.node.ObjectNode attachment = included.addObject(); attachment.put("type", "Attachment"); attachment.put("id", "5"); attachment.putObject("attributes").put("filename", "image.jpg");
        org.quelea.planningcenter.jsonapi.ResourceConverter converter = new org.quelea.planningcenter.jsonapi.ResourceConverter(mapper, Item.class, ItemNote.class, ItemNoteCategory.class, ItemTime.class, Media.class, Attachment.class, AttachmentType.class, Arrangement.class, Key.class, Layout.class, Song.class, Person.class, Plan.class, PlanTime.class, PlanPerson.class, Schedule.class, Contributor.class, Series.class, ServiceType.class, org.quelea.planningcenter.model.services.Folder.class, Team.class, TimePreferenceOption.class);
        Item item = converter.readDocument(mapper.writeValueAsBytes(root), Item.class).get();
        assertEquals("Worship", item.getItemNotes().get(0).getCategoryName());
        assertEquals("Sing softly", item.getItemNotes().get(0).getContent());
        assertEquals("Worship", item.getItemNotes().get(0).getItemNoteCategory().getName());
        assertEquals(60, item.getItemTimes().get(0).getLength());
        assertEquals("Background", item.getMedia().getTitle()); assertEquals("image.jpg", item.getSelectedAttachment().getFilename());
    }
    @Test void songArrangementAndKeyPaths() {
        ApiClient retrofit = new ApiClient.Builder().baseUrl("https://example.com/services/v2/")
                .converter(new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Song.class, Arrangement.class, Key.class, Attachment.class)).build();
        OrganizationPath root = new OrganizationPath(retrofit);
        assertTrue(root.song("1").api().get().request().url().encodedPath().endsWith("/songs/1/"));
        assertTrue(root.song("1").arrangements().api().get().request().url().encodedPath().endsWith("/songs/1/arrangements/"));
        assertTrue(root.song("1").arrangement("2").keys().api().get().request().url().encodedPath().endsWith("/songs/1/arrangements/2/keys/"));
        assertTrue(root.song("1").arrangement("2").key("3").attachments().api().get().request().url().encodedPath().endsWith("/songs/1/arrangements/2/keys/3/attachments/"));
        assertTrue(root.song("1").attachments().api().get().request().url().encodedPath().endsWith("/songs/1/attachments/"));
    }
    @Test void planAndItemAttachmentPaths() {
        ApiClient retrofit = new ApiClient.Builder().baseUrl("https://example.com/services/v2/")
                .converter(new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Attachment.class, AttachmentActivity.class)).build();
        org.quelea.planningcenter.path.services.PlanPath plan = new OrganizationPath(retrofit).serviceType("1").plan("2");
        assertTrue(plan.attachments().api().get().request().url().encodedPath().endsWith("/service_types/1/plans/2/attachments/"));
        assertTrue(plan.item("3").attachments().api().get().request().url().encodedPath().endsWith("/service_types/1/plans/2/items/3/attachments/"));
        assertTrue(plan.item("3").attachment("4").api().open().request().url().encodedPath().endsWith("/items/3/attachments/4/open"));
    }
    @Test void planTimesAndTeamMembersSupportQueries() {
        ApiClient retrofit = new ApiClient.Builder().baseUrl("https://example.com/services/v2/")
                .converter(new ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), PlanTime.class, PlanPerson.class)).build();
        org.quelea.planningcenter.path.services.PlanPath plan = new OrganizationPath(retrofit).serviceType("1").plan("2");
        assertTrue(plan.planTimes().api().get().request().url().encodedPath().endsWith("/service_types/1/plans/2/plan_times/"));
        org.quelea.planningcenter.http.ApiUrl url = plan.teamMembers().api().get(Collections.singletonMap("filter", "confirmed")).request().url();
        assertTrue(url.encodedPath().endsWith("/service_types/1/plans/2/team_members/"));
        assertEquals("confirmed", url.queryParameter("filter"));
    }
}
