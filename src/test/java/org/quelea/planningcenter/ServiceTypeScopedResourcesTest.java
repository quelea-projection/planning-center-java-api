package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PlanWrite;
import static org.junit.jupiter.api.Assertions.*;
class ServiceTypeScopedResourcesTest {
    @Test void readsTeamsAndWritesUnscopedPlan() throws Exception {
        List<String> paths=new ArrayList<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{String p=e.getRequestURI().getPath();paths.add(e.getRequestMethod()+" "+p);if(e.getRequestMethod().equals("DELETE")){e.sendResponseHeaders(204,-1);e.close();return;}
            boolean team=p.contains("/teams/");String v="{\"type\":\""+(team?"Team":"Plan")+"\",\"id\":\"3\",\"attributes\":{}}";
            byte[] data=("{\"data\":"+(p.endsWith("/teams/")?"["+v+"]":v)+"}").getBytes(StandardCharsets.UTF_8);e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("3",c.services().serviceType("1").teams().api().get().execute().body().get().get(0).getId());
            assertEquals("3",c.services().serviceType("1").team("3").api().get().execute().body().get().getId());
            assertTrue(c.services().serviceType("1").unscopedPlan("3").api().update(PlanWrite.document("3",new ObjectMapper().createObjectNode().put("title","Sunday"))).execute().isSuccessful());
            assertTrue(c.services().serviceType("1").unscopedPlan("3").api().delete().execute().isSuccessful());
            assertEquals("GET /services/v2/service_types/1/teams/",paths.get(0));assertEquals("GET /services/v2/service_types/1/teams/3/",paths.get(1));
            assertEquals("PATCH /services/v2/service_types/1/unscoped_plans/3/",paths.get(2));assertEquals("DELETE /services/v2/service_types/1/unscoped_plans/3/",paths.get(3));
        } finally {server.stop(0);}
    }
}
