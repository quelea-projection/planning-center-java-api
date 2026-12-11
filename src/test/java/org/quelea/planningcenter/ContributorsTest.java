package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ContributorsTest {
    @Test void readsContributorsFromServiceTypeAndSeriesPlans() throws Exception {
        List<String> paths=new ArrayList<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{String path=e.getRequestURI().getPath();paths.add(e.getRequestURI().toString());
            String item="{\"type\":\"Contributor\",\"id\":\"3\",\"attributes\":{\"full_name\":\"Alex\"}}";
            byte[] data=("{\"data\":"+(path.endsWith("/contributors/")?"["+item+"]":item)+"}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {
            PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("Alex",c.services().serviceType("1").plan("2").contributors().api().get(Collections.singletonMap("per_page","10")).execute().body().get().get(0).getFullName());
            assertEquals("Alex",c.services().series("4").plan("2").contributor("3").api().get().execute().body().get().getFullName());
            assertEquals("/services/v2/service_types/1/plans/2/contributors/?per_page=10",paths.get(0));
            assertEquals("/services/v2/series/4/plans/2/contributors/3/",paths.get(1));
        } finally {server.stop(0);}
    }
}
