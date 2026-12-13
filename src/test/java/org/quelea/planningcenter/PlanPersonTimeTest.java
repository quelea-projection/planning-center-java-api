package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.PlanPersonTime;
import org.quelea.planningcenter.model.services.PlanPerson;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.model.services.PlanTime;
import org.quelea.planningcenter.path.services.PlanPersonTimePath;
import org.quelea.planningcenter.path.services.PlanPersonTimesPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class PlanPersonTimeTest {
    @Test void readsPlanPersonTimesAtServiceTypeAndPersonScopes() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); requests.add(e.getRequestURI().toString());
            String item = "{\"type\":\"PlanPersonTime\",\"id\":\"3\",\"attributes\":{\"status\":\"C\",\"created_at\":\"2026-01-01T10:00:00Z\",\"updated_at\":\"2026-01-02T10:00:00Z\"}}";
            byte[] data = ("{\"data\":" + (path.endsWith("/plan_person_times/") ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            for (int scope = 0; scope < 2; scope++) {
                PlanPersonTimesPath list = scope == 0 ? client.services().serviceType("1").planPersonTimes() : client.services().person("2").planPerson("3").times();
                PlanPersonTimePath single = scope == 0 ? client.services().serviceType("1").planPersonTime("3") : client.services().person("2").planPerson("3").time("3");
                assertEquals("C", list.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getStatus());
                assertEquals(Instant.parse("2026-01-01T10:00:00Z"), single.api().get().execute().body().get().getCreatedAt());
            }
            assertEquals("/services/v2/service_types/1/plan_person_times/?per_page=10", requests.get(0));
            assertEquals("/services/v2/service_types/1/plan_person_times/3/", requests.get(1));
            assertEquals("/services/v2/people/2/plan_people/3/plan_person_times/?per_page=10", requests.get(2));
            assertEquals("/services/v2/people/2/plan_people/3/plan_person_times/3/", requests.get(3));
        } finally { server.stop(0); }
    }
}
