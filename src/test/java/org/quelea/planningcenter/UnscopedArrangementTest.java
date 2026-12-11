package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class UnscopedArrangementTest {
    @Test void readsUnscopedArrangementsAndRestores() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); paths.add(e.getRequestMethod()+" "+e.getRequestURI());
            if (path.endsWith("/unarchive")) {e.sendResponseHeaders(204,-1);e.close();return;}
            String item = "{\"type\":\"Arrangement\",\"id\":\"3\",\"attributes\":{\"name\":\"Archived\"}}";
            byte[] data = ("{\"data\":"+(path.endsWith("/unscoped_arrangements/") ? "["+item+"]" : item)+"}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();
        });server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("Archived",c.services().song("1").unscopedArrangements().api().get(Collections.singletonMap("per_page","10")).execute().body().get().get(0).getName());
            assertEquals("Archived",c.services().song("1").unscopedArrangement("3").api().get().execute().body().get().getName());
            assertTrue(c.services().song("1").api().unarchiveArrangement("3").execute().isSuccessful());
            assertEquals("GET /services/v2/songs/1/unscoped_arrangements/?per_page=10",paths.get(0));
            assertEquals("GET /services/v2/songs/1/unscoped_arrangements/3/",paths.get(1));
            assertEquals("POST /services/v2/songs/1/unscoped_arrangements/3/unarchive",paths.get(2));
        } finally {server.stop(0);}
    }
}
