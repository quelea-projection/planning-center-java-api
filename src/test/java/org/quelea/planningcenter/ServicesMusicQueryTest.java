package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.SongWrite;
import org.quelea.planningcenter.service.services.ArrangementWrite;
import org.quelea.planningcenter.service.services.KeyWrite;
import static org.junit.jupiter.api.Assertions.*;

class ServicesMusicQueryTest {
    @Test void sendsSparseFieldsAndIncludesOnMusicReadsAndWrites() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            String type = path.contains("/song_schedules/") ? "SongSchedule" : path.contains("/keys/") ? "Key" : path.contains("/arrangements/") ? "Arrangement" : "Song";
            String attributes = type.equals("Song") ? "{\"title\":\"Hope\"}" : type.equals("Arrangement") ? "{\"name\":\"Original\",\"mtid\":\"m1\",\"rehearsal_mix_id\":\"r1\",\"rehearsal_mix_thumbnail\":\"https://example.com/image\"}" : type.equals("Key") ? "{\"name\":\"C\"}" : "{\"plan_dates\":\"Sunday\"}";
            String item = "{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":" + attributes + "}";
            byte[] data = ("{\"data\":" + item + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ObjectMapper mapper = new ObjectMapper();
            assertEquals("Hope", c.services().song("1").api().get(Collections.singletonMap("fields[Song]", "title")).execute().body().get().getTitle());
            assertTrue(c.services().song("1").api().update(SongWrite.document("1", mapper.createObjectNode().put("title", "Hope")), Collections.singletonMap("fields[Song]", "title")).execute().isSuccessful());
            assertTrue(c.services().songs().api().create(SongWrite.document(null, mapper.createObjectNode().put("title", "Hope")), Collections.singletonMap("fields[Song]", "title")).execute().isSuccessful());
            org.quelea.planningcenter.model.services.Arrangement arrangement = c.services().song("1").arrangement("2").api().get(Collections.singletonMap("include", "keys")).execute().body().get();
            assertEquals("m1", arrangement.getMtid());
            assertEquals("r1", arrangement.getRehearsalMixId());
            assertEquals("https://example.com/image", arrangement.getRehearsalMixThumbnail());
            assertTrue(c.services().song("1").arrangement("2").api().update(ArrangementWrite.document("2", mapper.createObjectNode().put("name", "Original")), Collections.singletonMap("include", "keys")).execute().isSuccessful());
            assertTrue(c.services().song("1").arrangements().api().create(ArrangementWrite.document(null, mapper.createObjectNode().put("name", "Original")), Collections.singletonMap("include", "keys")).execute().isSuccessful());
            assertEquals("C", c.services().song("1").arrangement("2").key("3").api().get(Collections.singletonMap("fields[Key]", "name")).execute().body().get().getName());
            assertTrue(c.services().song("1").arrangement("2").key("3").api().update(KeyWrite.document("3", mapper.createObjectNode().put("name", "C")), Collections.singletonMap("fields[Key]", "name")).execute().isSuccessful());
            assertTrue(c.services().song("1").arrangement("2").keys().api().create(KeyWrite.document(null, mapper.createObjectNode().put("name", "C")), Collections.singletonMap("fields[Key]", "name")).execute().isSuccessful());
            assertEquals("Sunday", c.services().song("1").schedule("3").api().get(Collections.singletonMap("fields[SongSchedule]", "plan_dates")).execute().body().get().getPlanDates());
            assertEquals("GET /services/v2/songs/1/?fields%5BSong%5D=title", requests.get(0));
            assertEquals("PATCH /services/v2/songs/1/?fields%5BSong%5D=title", requests.get(1));
            assertEquals("POST /services/v2/songs/?fields%5BSong%5D=title", requests.get(2));
            assertEquals("GET /services/v2/songs/1/arrangements/2/?include=keys", requests.get(3));
            assertEquals("PATCH /services/v2/songs/1/arrangements/2/?include=keys", requests.get(4));
            assertEquals("POST /services/v2/songs/1/arrangements/?include=keys", requests.get(5));
            assertEquals("GET /services/v2/songs/1/arrangements/2/keys/3/?fields%5BKey%5D=name", requests.get(6));
            assertEquals("PATCH /services/v2/songs/1/arrangements/2/keys/3/?fields%5BKey%5D=name", requests.get(7));
            assertEquals("POST /services/v2/songs/1/arrangements/2/keys/?fields%5BKey%5D=name", requests.get(8));
            assertEquals("GET /services/v2/songs/1/song_schedules/3/?fields%5BSongSchedule%5D=plan_dates", requests.get(9));
        } finally { server.stop(0); }
    }
}
