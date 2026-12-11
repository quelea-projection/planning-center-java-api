package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ServicesMeTest {
    @Test void readsCurrentServicesPersonWithQuery() throws Exception {
        AtomicReference<String> uri=new AtomicReference<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{uri.set(e.getRequestURI().toString());byte[] data="{\"data\":{\"type\":\"Person\",\"id\":\"3\",\"attributes\":{\"first_name\":\"Alex\"}}}".getBytes(StandardCharsets.UTF_8);e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("Alex",c.services().me().api().get(Collections.singletonMap("fields[Person]","first_name")).execute().body().get().getFirstName());
            assertEquals("/services/v2/me/?fields%5BPerson%5D=first_name",uri.get());
        } finally {server.stop(0);}
    }
}
