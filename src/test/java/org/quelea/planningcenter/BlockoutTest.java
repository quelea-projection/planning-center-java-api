package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Blockout;
import org.quelea.planningcenter.model.services.BlockoutDate;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.model.services.Organization;
import org.quelea.planningcenter.path.services.BlockoutPath;
import org.quelea.planningcenter.path.services.BlockoutsPath;
import org.quelea.planningcenter.service.services.BlockoutWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;
class BlockoutTest {
    @Test void readsWritesAndListsOccurrences() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(); byte[] buf = new byte[256]; int n;
            while ((n = e.getRequestBody().read(buf)) != -1) out.write(buf, 0, n);
            String path = e.getRequestURI().getPath(); requests.add(e.getRequestMethod() + " " + e.getRequestURI() + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            boolean date = path.contains("/blockout_dates/");
            boolean list = (path.endsWith("/blockouts/") && e.getRequestMethod().equals("GET")) || path.endsWith("/blockout_dates/");
            String item = date ? "{\"type\":\"BlockoutDate\",\"id\":\"5\",\"attributes\":{\"starts_at\":\"2027-01-03T09:00:00Z\",\"time_zone\":\"Europe/London\"}}" : "{\"type\":\"Blockout\",\"id\":\"3\",\"attributes\":{\"reason\":\"Holiday\",\"repeat_frequency\":\"every_1\"}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            BlockoutsPath collection = client.services().person("1").blockouts();
            BlockoutPath blockout = client.services().person("1").blockout("3");
            assertEquals("Holiday", collection.api().get(Collections.singletonMap("filter", "future")).execute().body().get().get(0).getReason());
            assertTrue(collection.api().create(BlockoutWrite.document(null, new ObjectMapper().createObjectNode().put("reason", "Holiday"))).execute().isSuccessful());
            assertEquals("every_1", blockout.api().get().execute().body().get().getRepeatFrequency());
            assertTrue(blockout.api().update(BlockoutWrite.document("3", new ObjectMapper().createObjectNode().put("reason", "Trip"))).execute().isSuccessful());
            assertEquals("Europe/London", blockout.dates().api().get().execute().body().get().get(0).getTimeZone());
            assertEquals("2027-01-03T09:00:00Z", blockout.date("5").api().get().execute().body().get().getStartsAt());
            assertTrue(blockout.api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).contains("/people/1/blockouts/?filter=future"));
            assertTrue(requests.get(1).contains("\"type\":\"Blockout\""));
            assertTrue(requests.get(3).startsWith("PATCH /services/v2/people/1/blockouts/3/"));
            assertTrue(requests.get(4).contains("/blockouts/3/blockout_dates/"));
            assertTrue(requests.get(5).contains("/blockouts/3/blockout_dates/5/"));
            assertTrue(requests.get(6).startsWith("DELETE /services/v2/people/1/blockouts/3/"));
        } finally { server.stop(0); }
    }
}
