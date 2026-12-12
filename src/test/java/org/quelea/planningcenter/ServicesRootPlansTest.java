package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ServicesRootPlansTest {
    @Test void returnsRawResponsesAndErrorsWithoutAssumingResourceType() throws Exception {
        List<String> requests=new ArrayList<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{requests.add(e.getRequestURI().toString());boolean failure=e.getRequestURI().getPath().endsWith("/missing");
            byte[] data=(failure?"{\"errors\":[]}":"{\"data\":[]}").getBytes(StandardCharsets.UTF_8);e.sendResponseHeaders(failure?404:200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("{\"data\":[]}",c.services().api().plans(Collections.singletonMap("per_page","10")).execute().body().string());
            assertEquals("{\"data\":[]}",c.services().api().plan("x y",Collections.emptyMap()).execute().body().string());
            assertEquals(404,c.services().api().plan("missing",Collections.emptyMap()).execute().code());
            assertEquals("/services/v2/plans?per_page=10",requests.get(0));assertEquals("/services/v2/plans/x%20y",requests.get(1));
        } finally {server.stop(0);}
    }
}
