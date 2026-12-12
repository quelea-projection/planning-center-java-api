package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.NeededPositionService;
import org.quelea.planningcenter.service.services.PlanTimeWrite;
import org.quelea.planningcenter.service.services.PlanWrite;
import static org.junit.jupiter.api.Assertions.*;

class SeriesNeededPositionAssociationsTest {
    @Test void accessesRelatedTeamAndTimeAndWritesSeriesPlan() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> documents = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            documents.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            String type = path.contains("/team") ? "Team" : path.contains("/time") ? "PlanTime" : "Plan";
            String item = "{\"type\":\"" + type + "\",\"id\":\"5\",\"attributes\":{}}";
            byte[] data = ("{\"data\":" + item + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            NeededPositionService position = c.services().series("1").plan("2").neededPosition("3").api();
            assertEquals("5", position.team().execute().body().get().getId());
            assertEquals("5", position.teamById("5").execute().body().get().getId());
            assertEquals("5", position.time().execute().body().get().getId());
            assertEquals("5", position.timeById("5", Collections.singletonMap("fields[PlanTime]", "name")).execute().body().get().getId());
            ObjectMapper mapper = new ObjectMapper();
            assertTrue(position.updateTimeById("5", PlanTimeWrite.document("5", mapper.createObjectNode().put("name", "Service"))).execute().isSuccessful());
            assertTrue(position.deleteTimeById("5").execute().isSuccessful());
            assertTrue(c.services().series("1").plan("2").api().update(PlanWrite.document("2", mapper.createObjectNode().put("title", "Welcome"))).execute().isSuccessful());
            assertTrue(c.services().series("1").plan("2").api().delete().execute().isSuccessful());
            String base = "/services/v2/series/1/plans/2/needed_positions/3/";
            assertEquals("GET " + base + "team", requests.get(0));
            assertEquals("GET " + base + "team/5", requests.get(1));
            assertEquals("GET " + base + "time", requests.get(2));
            assertEquals("GET " + base + "time/5?fields%5BPlanTime%5D=name", requests.get(3));
            assertEquals("PATCH " + base + "time/5", requests.get(4));
            assertEquals("PlanTime", mapper.readTree(documents.get(4)).at("/data/type").asText());
            assertEquals("DELETE " + base + "time/5", requests.get(5));
            assertEquals("PATCH /services/v2/series/1/plans/2/", requests.get(6));
            assertEquals("Plan", mapper.readTree(documents.get(6)).at("/data/type").asText());
            assertEquals("DELETE /services/v2/series/1/plans/2/", requests.get(7));
        } finally { server.stop(0); }
    }
}
