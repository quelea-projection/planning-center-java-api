package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TeamAssociationsTest {
    @Test void readsSignupTeamsAndTeamPeople() throws Exception {
        List<String> paths=new ArrayList<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{String path=e.getRequestURI().getPath();paths.add(e.getRequestURI().toString());boolean people=path.contains("/people/");boolean list=path.endsWith("/people/")||path.endsWith("/signup_teams/");
            String item="{\"type\":\""+(people?"Person":"Team")+"\",\"id\":\"3\",\"attributes\":{}}";
            byte[] data=("{\"data\":"+(list?"["+item+"]":item)+"}").getBytes(StandardCharsets.UTF_8);e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("3",c.services().serviceType("1").plan("2").signupTeams().api().get().execute().body().get().get(0).getId());
            assertEquals("3",c.services().serviceType("1").plan("2").signupTeam("3").api().get().execute().body().get().getId());
            assertEquals("3",c.services().team("4").people().api().get(Collections.singletonMap("per_page","10")).execute().body().get().get(0).getId());
            assertEquals("3",c.services().team("4").person("3").api().get().execute().body().get().getId());
            assertEquals("/services/v2/service_types/1/plans/2/signup_teams/",paths.get(0));
            assertEquals("/services/v2/teams/4/people/?per_page=10",paths.get(2));
            assertEquals("/services/v2/teams/4/people/3/",paths.get(3));
        } finally {server.stop(0);}
    }
}
