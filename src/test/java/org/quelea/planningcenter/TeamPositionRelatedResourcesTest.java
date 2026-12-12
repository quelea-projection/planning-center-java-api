package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TeamPositionRelatedResourcesTest {
    @Test void readsIndividualTagAndTeam() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{String path=e.getRequestURI().getPath();paths.add(path);String type=path.contains("/tags/")?"Tag":"Team";
            byte[] data=("{\"data\":{\"type\":\""+type+"\",\"id\":\"4\",\"attributes\":{\"name\":\"Music\"}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("Music",c.services().serviceType("1").teamPosition("2").tag("4").api().get().execute().body().get().getName());
            assertEquals("Music",c.services().serviceType("1").teamPosition("2").team("4").api().get().execute().body().get().getName());
            assertEquals("/services/v2/service_types/1/team_positions/2/tags/4/",paths.get(0));
            assertEquals("/services/v2/service_types/1/team_positions/2/team/4/",paths.get(1));
        } finally {server.stop(0);}
    }
}
