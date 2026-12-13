package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.NeededPosition;
import org.quelea.planningcenter.model.services.Team;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.model.services.PlanTime;
import org.quelea.planningcenter.model.services.TimePreferenceOption;
import org.quelea.planningcenter.path.services.NeededPositionPath;
import org.quelea.planningcenter.path.services.NeededPositionsPath;
import org.quelea.planningcenter.service.services.NeededPositionWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class NeededPositionTest {
    @Test void readsCreatesUpdatesAndDeletesNeededPositions() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buf = new byte[256]; int n;
            while ((n = e.getRequestBody().read(buf)) != -1) out.write(buf, 0, n);
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestMethod() + " " + e.getRequestURI() + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            String item = "{\"type\":\"NeededPosition\",\"id\":\"3\",\"attributes\":{\"quantity\":2,\"scheduled_to\":\"all\",\"team_position_name\":\"Piano\"}}";
            boolean list = path.endsWith("/needed_positions/") && e.getRequestMethod().equals("GET");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            NeededPositionsPath collection = client.services().serviceType("1").plan("2").neededPositions();
            NeededPositionPath individual = client.services().serviceType("1").plan("2").neededPosition("3");
            assertEquals("Piano", collection.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getTeamPositionName());
            assertEquals(Integer.valueOf(2), individual.api().get().execute().body().get().getQuantity());
            assertEquals("all", collection.api().create(NeededPositionWrite.document(null, new ObjectMapper().createObjectNode().put("quantity", 2).put("time_id", "9"))).execute().body().get().getScheduledTo());
            assertTrue(individual.api().update(NeededPositionWrite.document("3", new ObjectMapper().createObjectNode().put("quantity", 1))).execute().isSuccessful());
            assertTrue(individual.api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("GET /services/v2/service_types/1/plans/2/needed_positions/?per_page=10"));
            assertTrue(requests.get(1).startsWith("GET /services/v2/service_types/1/plans/2/needed_positions/3/"));
            assertTrue(requests.get(2).startsWith("POST /services/v2/service_types/1/plans/2/needed_positions/"));
            assertTrue(requests.get(2).contains("\"type\":\"NeededPosition\""));
            assertTrue(requests.get(2).contains("\"time_id\":\"9\""));
            assertTrue(requests.get(3).startsWith("PATCH /services/v2/service_types/1/plans/2/needed_positions/3/"));
            assertTrue(requests.get(4).startsWith("DELETE /services/v2/service_types/1/plans/2/needed_positions/3/"));
        } finally { server.stop(0); }
    }
}
