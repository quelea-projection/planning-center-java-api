package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MediaScheduleTest {
    @Test void readsCollectionAndIndividualSchedule() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            request.set(exchange.getRequestURI().toString());
            String item = "{\"type\":\"MediaSchedule\",\"id\":\"3\",\"attributes\":{\"plan_dates\":\"Sunday\",\"plan_short_dates\":\"Sun\",\"plan_sort_date\":\"2026-01-01T12:00:00Z\",\"service_type_name\":\"Worship\"}}";
            byte[] body = ("{\"data\":" + (exchange.getRequestURI().getPath().endsWith("/3/") ? item : "[" + item + "]") + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Sun", client.services().media("1").schedules().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getPlanShortDates());
            assertTrue(request.get().endsWith("/media/1/media_schedules/?per_page=10"));
            assertEquals(Instant.parse("2026-01-01T12:00:00Z"), client.services().media("1").schedule("3").api().get().execute().body().get().getPlanSortDate());
            assertTrue(request.get().endsWith("/media/1/media_schedules/3/"));
        } finally { server.stop(0); }
    }
}
