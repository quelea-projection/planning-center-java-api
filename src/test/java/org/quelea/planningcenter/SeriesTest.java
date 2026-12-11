package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SeriesTest {
    @Test void readsSeriesAndAssociatedPlans() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); paths.add(e.getRequestURI().toString());
            boolean plan = path.contains("/series/1/plans/");
            boolean list = path.endsWith("/series/") && !path.contains("/plans/") || path.endsWith("/plans/");
            String item = plan ? "{\"type\":\"Plan\",\"id\":\"2\",\"attributes\":{\"title\":\"Sunday\"}}" : "{\"type\":\"Series\",\"id\":\"1\",\"attributes\":{\"title\":\"Hope\"}}";
            byte[] data = ("{\"data\":" + (list ? "["+item+"]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Hope", c.services().series().api().get(Collections.singletonMap("where[title]", "Hope")).execute().body().get().get(0).getTitle());
            assertEquals("Hope", c.services().series("1").api().get().execute().body().get().getTitle());
            assertEquals("Sunday", c.services().series("1").plans().api().get().execute().body().get().get(0).getTitle());
            assertEquals("Sunday", c.services().series("1").plan("2").api().get().execute().body().get().getTitle());
            assertEquals("Hope", c.services().serviceType("3").plan("2").series().api().get().execute().body().get().getTitle());
            assertEquals("/services/v2/series/?where%5Btitle%5D=Hope", paths.get(0));
            assertEquals("/services/v2/series/1/plans/2/", paths.get(3));
            assertEquals("/services/v2/service_types/3/plans/2/series/", paths.get(4));
        } finally {server.stop(0);}
    }
}
