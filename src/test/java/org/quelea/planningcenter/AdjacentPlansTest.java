package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AdjacentPlansTest {
    @Test void readsNextAndPreviousPlans() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/",e->{
            String path=e.getRequestURI().getPath();paths.add(path);
            String title=path.endsWith("/next_plan/") ? "Next" : "Previous";
            byte[] body=("{\"data\":{\"type\":\"Plan\",\"id\":\"3\",\"attributes\":{\"title\":\""+title+"\"}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,body.length);e.getResponseBody().write(body);e.close();
        });server.start();
        try {
            PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("Next",c.services().serviceType("1").plan("2").nextPlan().api().get().execute().body().get().getTitle());
            assertEquals("Previous",c.services().serviceType("1").plan("2").previousPlan().api().get().execute().body().get().getTitle());
            assertEquals("/services/v2/service_types/1/plans/2/next_plan/",paths.get(0));
            assertEquals("/services/v2/service_types/1/plans/2/previous_plan/",paths.get(1));
        } finally {server.stop(0);}
    }
}
