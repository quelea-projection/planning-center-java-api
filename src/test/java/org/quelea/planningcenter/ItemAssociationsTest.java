package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ItemAssociationsTest {
    @Test void readsAssociatedSongMediaAndAttachments() throws Exception {
        List<String> paths=new ArrayList<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{
            String path=e.getRequestURI().getPath();paths.add(path);
            String type=path.endsWith("/song/")?"Song":path.endsWith("/arrangement/")?"Arrangement":path.endsWith("/key/")?"Key":path.endsWith("/media/")?"Media":"Attachment";
            byte[] data=("{\"data\":{\"type\":\""+type+"\",\"id\":\"5\",\"attributes\":{}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();
        });server.start();
        try {
            PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            org.quelea.planningcenter.path.services.ItemPath item=c.services().serviceType("1").plan("2").item("3");
            assertEquals("5",item.song().api().get().execute().body().get().getId());
            assertEquals("5",item.arrangement().api().get().execute().body().get().getId());
            assertEquals("5",item.key().api().get().execute().body().get().getId());
            assertEquals("5",item.associatedMedia().api().get().execute().body().get().getId());
            assertEquals("5",item.selectedAttachment().api().get().execute().body().get().getId());
            assertEquals("5",item.selectedBackground().api().get().execute().body().get().getId());
            String base="/services/v2/service_types/1/plans/2/items/3/";
            assertEquals(java.util.Arrays.asList(base+"song/",base+"arrangement/",base+"key/",base+"media/",base+"selected_attachment/",base+"selected_background/"),paths);
        } finally {server.stop(0);}
    }
}
