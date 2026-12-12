package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class LinkedPublishingEpisodeTest {
    @Test void readsLinkedEpisodeIdentifier() throws Exception {
        HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{byte[] data="{\"data\":{\"type\":\"Plan\",\"id\":\"3\",\"attributes\":{},\"relationships\":{\"linked_publishing_episode\":{\"data\":{\"type\":\"LinkedPublishingEpisode\",\"id\":\"7\"}}}}}".getBytes(StandardCharsets.UTF_8);e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            assertEquals("7",c.services().serviceType("1").plan("3").api().get().execute().body().get().getLinkedPublishingEpisode().getId());
        } finally {server.stop(0);}
    }
}
