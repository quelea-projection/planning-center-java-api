package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class UnscopedPlansTest {
    @Test void readsDeletedAndIndividualPlans() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{
            requests.add(e.getRequestURI().toString());
            String item="{\"type\":\"Plan\",\"id\":\"3\",\"attributes\":{\"title\":\"Old plan\"}}";
            byte[] data=("{\"data\":"+(e.getRequestURI().getPath().endsWith("/unscoped_plans/")?"["+item+"]":item)+"}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();
        });server.start();
        try {
            PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("Old plan",c.services().serviceType("1").unscopedPlans().api().get(Collections.singletonMap("filter","deleted")).execute().body().get().get(0).getTitle());
            assertEquals("Old plan",c.services().serviceType("1").unscopedPlan("3").api().get().execute().body().get().getTitle());
            assertTrue(requests.get(0).startsWith("/services/v2/service_types/1/unscoped_plans/?filter=deleted"));
            assertEquals("/services/v2/service_types/1/unscoped_plans/3/",requests.get(1));
        } finally {server.stop(0);}
    }
}
