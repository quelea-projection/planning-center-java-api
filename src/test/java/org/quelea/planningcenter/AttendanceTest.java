package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.DeserializationFeature;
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
import org.quelea.planningcenter.model.services.Attendance;
import org.quelea.planningcenter.model.services.PlanPerson;
import org.quelea.planningcenter.model.services.PlanTime;
import org.quelea.planningcenter.path.services.AttendancePath;
import org.quelea.planningcenter.path.services.AttendancesPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class AttendanceTest {
    @Test void readsAttendancesForPlansAndTheirRelationships() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            paths.add(exchange.getRequestURI().toString());
            String item = "{\"type\":\"Attendance\",\"id\":\"3\",\"attributes\":{\"check_ins_event_id\":\"10\",\"check_ins_event_period_id\":\"11\",\"checked_in_at\":\"2026-01-01T10:00:00Z\"},\"relationships\":{\"plan_time\":{\"data\":{\"type\":\"PlanTime\",\"id\":\"12\"}},\"plan_person\":{\"data\":{\"type\":\"PlanPerson\",\"id\":\"13\"}}}}";
            byte[] data = ("{\"data\":" + (path.endsWith("/attendances/") ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            for (int scope = 0; scope < 2; scope++) {
                org.quelea.planningcenter.path.services.PlanPath plan = scope == 0 ? client.services().serviceType("1").plan("2") : client.services().series("4").plan("2");
                Attendance result = plan.attendances().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
                assertEquals("10", result.getCheckInsEventId());
                assertEquals("11", result.getCheckInsEventPeriodId());
                assertEquals(Instant.parse("2026-01-01T10:00:00Z"), result.getCheckedInAt());
                assertEquals("12", result.getPlanTime().getId());
                assertEquals("13", result.getPlanPerson().getId());
                assertEquals("3", plan.attendance("3").api().get().execute().body().get().getId());
            }
            assertEquals("/services/v2/service_types/1/plans/2/attendances/?per_page=10", paths.get(0));
            assertEquals("/services/v2/service_types/1/plans/2/attendances/3/", paths.get(1));
            assertEquals("/services/v2/series/4/plans/2/attendances/?per_page=10", paths.get(2));
            assertEquals("/services/v2/series/4/plans/2/attendances/3/", paths.get(3));
        } finally { server.stop(0); }
    }
}
