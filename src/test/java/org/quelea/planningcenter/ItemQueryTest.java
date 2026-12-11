package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.ItemWrite;
import static org.junit.jupiter.api.Assertions.*;
class ItemQueryTest {
    @Test void readsAssignmentIncludeAndPassesQueryOnWrites() throws Exception {
        List<String> paths=new ArrayList<>(); HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{paths.add(e.getRequestMethod()+" "+e.getRequestURI());
            byte[] data="{\"data\":{\"type\":\"Item\",\"id\":\"3\",\"attributes\":{\"title\":\"Welcome\"},\"relationships\":{\"item_assignments\":{\"data\":[{\"type\":\"ItemAssignment\",\"id\":\"9\"}]}}}}".getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            org.quelea.planningcenter.path.services.PlanPath plan=c.services().serviceType("1").plan("2");
            assertEquals("9",plan.item("3").api().get(Collections.singletonMap("include","item_assignments")).execute().body().get().getItemAssignments().get(0).getId());
            assertTrue(plan.item("3").api().update(ItemWrite.document("3",new ObjectMapper().createObjectNode().put("title","Welcome")),Collections.singletonMap("include","song")).execute().isSuccessful());
            assertTrue(plan.items().api().create(ItemWrite.document(null,new ObjectMapper().createObjectNode().put("title","Welcome")),Collections.singletonMap("include","song")).execute().isSuccessful());
            assertEquals("GET /services/v2/service_types/1/plans/2/items/3/?include=item_assignments",paths.get(0));
            assertEquals("PATCH /services/v2/service_types/1/plans/2/items/3/?include=song",paths.get(1));
            assertEquals("POST /services/v2/service_types/1/plans/2/items/?include=song",paths.get(2));
        } finally {server.stop(0);}
    }
}
