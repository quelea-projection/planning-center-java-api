package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import static org.junit.jupiter.api.Assertions.*;

class ServicesResourceAttributesTest {
    @Test void decodesDocumentedMusicAndSchedulingAttributes() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            String type; String attrs;
            if (path.contains("/schedules/")) {
                type = "Schedule"; attrs = "{\"reschedule_declines\":\"volunteer\",\"can_rehearse\":true,\"organization_twenty_four_hour_time\":\"true\",\"plan_visible_to_me\":true,\"sort_date\":\"2026-01-01T12:00:00Z\"}";
            } else if (path.contains("/plan_times/")) {
                type = "PlanTime"; attrs = "{\"name\":\"Sunday\",\"live_starts_at\":\"2026-01-01T12:00:00Z\",\"live_ends_at\":\"2026-01-01T13:00:00Z\",\"scheduled_team_ids\":[\"6\"],\"special_service_time\":true}";
            } else if (path.contains("/keys/")) {
                type = "Key"; attrs = "{\"name\":\"Original\",\"starting_key\":\"C\",\"ending_key\":\"D\",\"starting_minor\":true,\"alternate_keys\":[{\"name\":\"Higher\",\"key\":\"E\"}]}";
            } else if (path.contains("/arrangements/")) {
                type = "Arrangement"; attrs = "{\"name\":\"Original\",\"bpm\":123.5,\"archived_at\":\"2026-01-01T12:00:00Z\",\"chord_chart_chord_color\":3,\"isrc\":123,\"rehearsal_mix_id\":\"mix\",\"sequence\":[\"Verse 1\"],\"sequence_short\":[\"V1\"],\"sequence_full\":[{\"label\":\"Verse\",\"number\":\"1\"}]}";
            } else if (path.contains("/songs/")) {
                type = "Song"; attrs = "{\"title\":\"Hope\",\"ccli_number\":1234,\"last_scheduled_short_dates\":\"Jan 1\",\"last_scheduled_at\":\"2026-01-01T12:00:00Z\",\"hidden\":true}";
            } else {
                type = "Media"; attrs = "{\"title\":\"Welcome\",\"preview_file_name\":\"preview.mp4\",\"preview_file_size\":2048,\"preview_updated_at\":\"2026-01-01T12:00:00Z\",\"thumbnail_file_name\":\"thumb.png\",\"thumbnail_file_size\":512,\"media_type\":\"video\"}";
            }
            byte[] data = ("{\"data\":{\"type\":\""+type+"\",\"id\":\"3\",\"attributes\":"+attrs+"}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Schedule schedule = c.services().person("1").schedule("3").api().get().execute().body().get();
            assertEquals("volunteer",schedule.getRescheduleDeclines()); assertEquals(Boolean.TRUE,schedule.getCanRehearse()); assertTrue(schedule.isPlanVisibleToMe());
            assertEquals(Instant.parse("2026-01-01T12:00:00Z"),schedule.getSortDate());
            PlanTime time = c.services().serviceType("1").planTime("3").api().get().execute().body().get();
            assertEquals(Instant.parse("2026-01-01T13:00:00Z"),time.getLiveEndsAt()); assertEquals(Arrays.asList("6"),time.getScheduledTeamIds()); assertEquals(Boolean.TRUE,time.getSpecialServiceTime());
            Song song = c.services().song("3").api().get().execute().body().get();
            assertEquals(1234,song.getCcliNumber()); assertEquals("Jan 1",song.getLastScheduledShortDates()); assertTrue(song.isHidden());
            Arrangement arrangement = c.services().song("1").arrangement("3").api().get().execute().body().get();
            assertEquals(123.5,arrangement.getBpm()); assertEquals("123",arrangement.getIsrc()); assertEquals("mix",arrangement.getRehearsalMixId());
            assertEquals("Verse",arrangement.getSequenceFull().get(0).getLabel()); assertEquals("1",arrangement.getSequenceFull().get(0).getNumber());
            Key key = c.services().song("1").arrangement("2").key("3").api().get().execute().body().get();
            assertEquals("C",key.getStartingKey()); assertEquals("D",key.getEndingKey()); assertTrue(key.isStartingMinor()); assertTrue(key.getAlternateKeys().get(0).contains("Higher"));
            Media media = c.services().media("3").api().get().execute().body().get();
            assertEquals("preview.mp4",media.getPreviewFileName()); assertEquals(2048,media.getPreviewFileSize()); assertEquals("thumb.png",media.getThumbnailFileName()); assertEquals(512,media.getThumbnailFileSize());
        } finally {server.stop(0);}
    }
}
