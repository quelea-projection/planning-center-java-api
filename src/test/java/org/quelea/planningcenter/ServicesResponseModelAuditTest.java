package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Live;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.model.services.PlanTemplate;
import org.quelea.planningcenter.model.services.TagGroup;
import org.quelea.planningcenter.model.services.TeamPosition;
import static org.junit.jupiter.api.Assertions.*;

class ServicesResponseModelAuditTest {
    @Test void readsDocumentedFieldsAndRelationshipShapes() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            String item;
            if (path.contains("/people/")) {
                item = "{\"type\":\"Person\",\"id\":\"1\",\"attributes\":{\"anniversary\":\"2001-02-03\",\"birthdate\":\"1990-04-05\",\"archived_at\":\"2026-01-01T10:00:00Z\",\"onboardings\":[{\"name\":\"welcome\"}],\"preferred_max_plans_per_day\":2,\"access_media_attachments\":true}}";
            } else if (path.contains("/plan_templates/")) {
                item = "{\"type\":\"PlanTemplate\",\"id\":\"2\",\"attributes\":{\"name\":\"Sunday\",\"item_count\":3,\"note_count\":2,\"team_count\":1,\"multi_day\":true,\"can_view_order\":true,\"prefers_order_view\":true,\"rehearsable\":true},\"relationships\":{\"created_by\":{\"data\":{\"type\":\"Person\",\"id\":\"7\"}}}}";
            } else if (path.contains("/tag_groups/")) {
                item = "{\"type\":\"TagGroup\",\"id\":\"3\",\"attributes\":{\"name\":\"Skills\",\"allow_multiple_selections\":true,\"required\":false,\"service_type_folder_name\":\"Music\",\"tags_for\":\"person\"}}";
            } else if (path.contains("/team_positions/")) {
                item = "{\"type\":\"TeamPosition\",\"id\":\"4\",\"attributes\":{\"name\":\"Keys\",\"sequence\":2,\"negative_tag_groups\":[\"9\"],\"tag_groups\":[\"8\"],\"tags\":[\"7\"]},\"relationships\":{\"team\":{\"data\":{\"type\":\"Team\",\"id\":\"5\"}},\"tags\":{\"data\":[{\"type\":\"Tag\",\"id\":\"7\"}]}}}";
            } else {
                item = "{\"type\":\"Live\",\"id\":\"6\",\"attributes\":{\"can_chat\":true,\"can_control\":false,\"can_control_video_feed\":true,\"can_take_control\":true,\"chat_room_channel\":\"chat\",\"dates\":\"Sunday\",\"live_channel\":\"live\",\"series_title\":\"Hope\",\"title\":\"Service\"}}";
            }
            byte[] data = ("{\"data\":" + item + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Person p = c.services().person("1").api().get().execute().body().get();
            assertEquals(LocalDate.parse("2001-02-03"), p.getAnniversary());
            assertEquals(LocalDate.parse("1990-04-05"), p.getBirthdate());
            assertEquals(Instant.parse("2026-01-01T10:00:00Z"), p.getArchivedAt());
            assertEquals("welcome", p.getOnboardings().get(0).get("name").asText());
            assertEquals(Integer.valueOf(2), p.getPreferredMaxPlansPerDay());
            assertEquals(Boolean.TRUE, p.getAccessMediaAttachments());
            PlanTemplate template = c.services().serviceType("1").planTemplate("2").api().get().execute().body().get();
            assertEquals("Sunday", template.getName());
            assertEquals(3, template.getItemCount()); assertEquals(2, template.getNoteCount()); assertEquals(1, template.getTeamCount());
            assertTrue(template.isMultiDay()); assertTrue(template.isCanViewOrder()); assertTrue(template.isPrefersOrderView()); assertTrue(template.isRehearsable());
            assertEquals("7", template.getCreatedBy().getId());
            TagGroup group = c.services().tagGroup("3").api().get().execute().body().get();
            assertEquals("person", group.getTagsFor()); assertEquals("Music", group.getServiceTypeFolderName());
            assertEquals(Boolean.TRUE, group.getAllowMultipleSelections()); assertEquals(Boolean.FALSE, group.getRequired());
            TeamPosition position = c.services().serviceType("1").teamPosition("4").api().get().execute().body().get();
            assertEquals("9", position.getNegativeTagGroups().get(0).asText()); assertEquals("8", position.getTagGroups().get(0).asText());
            assertEquals("7", position.getTags().get(0).asText()); assertEquals("7", position.getTagResources().get(0).getId());
            assertEquals("5", position.getTeam().getId());
            Live live = c.services().series("1").plan("2").live("6").api().get().execute().body().get();
            assertEquals(Boolean.TRUE, live.getCanChat()); assertEquals(Boolean.FALSE, live.getCanControl());
            assertEquals(Boolean.TRUE, live.getCanControlVideoFeed()); assertEquals(Boolean.TRUE, live.getCanTakeControl());
            assertEquals("chat", live.getChatRoomChannel()); assertEquals("live", live.getLiveChannel());
            assertEquals("Hope", live.getSeriesTitle()); assertEquals("Service", live.getTitle()); assertEquals("Sunday", live.getDates());
        } finally { server.stop(0); }
    }
}
