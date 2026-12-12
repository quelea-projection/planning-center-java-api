package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class IndividualTagPathsTest {
    @Test void readsTagsThroughDocumentedParents() throws Exception {
        List<String> paths=new ArrayList<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{paths.add(e.getRequestURI().getPath());byte[] data="{\"data\":{\"type\":\"Tag\",\"id\":\"5\",\"attributes\":{\"name\":\"Music\"}}}".getBytes(StandardCharsets.UTF_8);e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("Music",c.services().person("1").tag("5").api().get().execute().body().get().getName());
            assertEquals("Music",c.services().song("2").tag("5").api().get().execute().body().get().getName());
            assertEquals("Music",c.services().song("2").arrangement("3").tag("5").api().get().execute().body().get().getName());
            assertEquals("Music",c.services().tagGroup("4").tag("5").api().get().execute().body().get().getName());
            assertEquals(java.util.Arrays.asList("/services/v2/people/1/tags/5/","/services/v2/songs/2/tags/5/","/services/v2/songs/2/arrangements/3/tags/5/","/services/v2/tag_groups/4/tags/5/"),paths);
        } finally {server.stop(0);}
    }
}
