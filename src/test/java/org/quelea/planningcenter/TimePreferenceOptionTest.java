package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TimePreferenceOptionTest {
    @Test void readsOptionsWithOrderingAndPagination() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            paths.add(e.getRequestURI().toString());
            String item = "{\"type\":\"TimePreferenceOption\",\"id\":\"3\",\"attributes\":{\"description\":\"Sunday\",\"day_of_week\":0,\"minute_of_day\":930}}";
            byte[] data = ("{\"data\":" + (e.getRequestURI().getPath().endsWith("/3/") ? item : "[" + item + "]") + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Sunday", c.services().serviceType("1").timePreferenceOptions().api().get(Collections.singletonMap("order", "day_of_week")).execute().body().get().get(0).getDescription());
            assertEquals(930, c.services().serviceType("1").timePreferenceOption("3").api().get().execute().body().get().getMinuteOfDay());
            assertEquals("/services/v2/service_types/1/time_preference_options/?order=day_of_week", paths.get(0));
            assertEquals("/services/v2/service_types/1/time_preference_options/3/", paths.get(1));
        } finally { server.stop(0); }
    }
}
