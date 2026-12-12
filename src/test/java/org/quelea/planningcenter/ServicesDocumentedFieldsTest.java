package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Item;
import org.quelea.planningcenter.model.services.Organization;
import org.quelea.planningcenter.model.services.PlanPerson;
import org.quelea.planningcenter.model.services.Series;
import org.quelea.planningcenter.model.services.TeamLeader;
import static org.junit.jupiter.api.Assertions.*;

class ServicesDocumentedFieldsTest {
    @Test void readsSparseAndStandardFieldsFromEachResource() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            String type; String attrs;
            if (path.contains("/items/")) {
                type = "Item"; attrs = "\"assigned_leader_ids\":[1,\"2\"],\"assigned_unfilled_position_ids\":[3]";
            } else if (path.contains("/plan_people/")) {
                type = "PlanPerson"; attrs = "\"responds_to_person_name\":\"Alex\",\"scheduled_by_is_eligible_for_responds_to\":false,\"scheduled_by_name\":\"Sam\"";
            } else if (path.contains("/series/")) {
                type = "Series"; attrs = "\"artwork_original\":\"https://example.test/art\",\"has_artwork\":true";
            } else if (path.contains("/team_leaders/")) {
                type = "TeamLeader"; attrs = "\"first_name\":\"Alex\",\"full_name\":\"Alex Smith\",\"last_name\":\"Smith\",\"name_suffix\":\"Jr\",\"photo_thumbnail_url\":\"https://example.test/photo\",\"schedules_team\":false";
            } else {
                type = "Organization"; attrs = "\"allow_mp3_download\":false,\"calendar_starts_on_sunday\":true,\"ccli_auto_reporting_enabled\":true,\"extra_file_storage_allowed\":false,\"file_storage_extra_charges\":42,\"rehearsal_pack_connected\":true,\"required_to_set_download_permission\":\"editor\"";
            }
            byte[] body = ("{\"data\":{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":{" + attrs + "}}}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Item item = c.services().serviceType("1").plan("2").item("3").api().get(Collections.singletonMap("fields[Item]", "assigned_leader_ids,assigned_unfilled_position_ids")).execute().body().get();
            assertEquals(1, item.getAssignedLeaderIds().get(0).asInt());
            assertEquals("2", item.getAssignedLeaderIds().get(1).asText());
            assertEquals(3, item.getAssignedUnfilledPositionIds().get(0).asInt());
            PlanPerson person = c.services().person("1").planPerson("3").api().get(Collections.singletonMap("fields[PlanPerson]", "scheduled_by_name")).execute().body().get();
            assertEquals("Alex", person.getRespondsToPersonName());
            assertEquals(Boolean.FALSE, person.getScheduledByIsEligibleForRespondsTo());
            assertEquals("Sam", person.getScheduledByName());
            Series series = c.services().series("3").api().get().execute().body().get();
            assertEquals("https://example.test/art", series.getArtworkOriginal());
            assertEquals(Boolean.TRUE, series.getHasArtwork());
            TeamLeader leader = c.services().person("1").teamLeader("3").api().get().execute().body().get();
            assertEquals("Alex", leader.getFirstName()); assertEquals("Alex Smith", leader.getFullName());
            assertEquals("Smith", leader.getLastName()); assertEquals("Jr", leader.getNameSuffix());
            assertEquals("https://example.test/photo", leader.getPhotoThumbnailUrl()); assertEquals(Boolean.FALSE, leader.getSchedulesTeam());
            Organization org = c.services().api().get().execute().body().get();
            assertEquals(Boolean.FALSE, org.getAllowMp3Download()); assertEquals(Boolean.TRUE, org.getCalendarStartsOnSunday());
            assertEquals(Boolean.TRUE, org.getCcliAutoReportingEnabled()); assertEquals(Boolean.FALSE, org.getExtraFileStorageAllowed());
            assertEquals(Integer.valueOf(42), org.getFileStorageExtraCharges()); assertEquals(Boolean.TRUE, org.getRehearsalPackConnected());
            assertEquals("editor", org.getRequiredToSetDownloadPermission());
        } finally { server.stop(0); }
    }
}
