package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TemplateMemberItemTest {
    @Test void readsIndividualTemplateItemsAndPlanMembers() throws Exception {
        List<String> paths=new ArrayList<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{String path=e.getRequestURI().getPath();paths.add(path);String type=path.contains("/items/")?"Item":"PlanPerson";
            byte[] data=("{\"data\":{\"type\":\""+type+"\",\"id\":\"3\",\"attributes\":{}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {
            PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("3",c.services().serviceType("1").planTemplate("2").item("3").api().get().execute().body().get().getId());
            assertEquals("3",c.services().serviceType("1").planTemplate("2").teamMember("3").api().get().execute().body().get().getId());
            assertEquals("3",c.services().serviceType("1").plan("4").teamMember("3").api().get().execute().body().get().getId());
            assertEquals("/services/v2/service_types/1/plan_templates/2/items/3/",paths.get(0));
            assertEquals("/services/v2/service_types/1/plan_templates/2/team_members/3/",paths.get(1));
            assertEquals("/services/v2/service_types/1/plans/4/team_members/3/",paths.get(2));
        } finally {server.stop(0);}
    }
}
