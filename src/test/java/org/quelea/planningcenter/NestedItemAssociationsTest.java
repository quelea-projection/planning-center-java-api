package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.path.services.ItemPath;
import org.quelea.planningcenter.service.services.*;
import static org.junit.jupiter.api.Assertions.*;
class NestedItemAssociationsTest {
    @Test void readsUpdatesAndDeletesAssociatedResources() throws Exception {
        List<String> requests=new ArrayList<>();HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",0),0);
        server.createContext("/",e->{String path=e.getRequestURI().getPath();requests.add(e.getRequestMethod()+" "+path);
            if(e.getRequestMethod().equals("DELETE")){e.sendResponseHeaders(204,-1);e.close();return;}
            String type=path.contains("/arrangement/")?"Arrangement":path.contains("/key/")?"Key":path.contains("/media/")?"Media":path.contains("/song/")?"Song":"Attachment";
            byte[] data=("{\"data\":{\"type\":\""+type+"\",\"id\":\"4\",\"attributes\":{}}}").getBytes(StandardCharsets.UTF_8);e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();});server.start();
        try {PlanningCenterClient c=PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");ItemPath i=c.services().serviceType("1").plan("2").item("3");ObjectMapper m=new ObjectMapper();
            assertTrue(i.arrangement("4").api().get().execute().isSuccessful());assertTrue(i.arrangement("4").api().update(ArrangementWrite.document("4",m.createObjectNode())).execute().isSuccessful());assertTrue(i.arrangement("4").api().delete().execute().isSuccessful());
            assertTrue(i.key("4").api().get().execute().isSuccessful());assertTrue(i.key("4").api().update(KeyWrite.document("4",m.createObjectNode())).execute().isSuccessful());assertTrue(i.key("4").api().delete().execute().isSuccessful());
            assertTrue(i.media("4").api().get().execute().isSuccessful());assertTrue(i.media("4").api().update(MediaWrite.document("4",m.createObjectNode())).execute().isSuccessful());assertTrue(i.media("4").api().delete().execute().isSuccessful());
            assertTrue(i.selectedAttachment("4").api().get().execute().isSuccessful());assertTrue(i.selectedAttachment("4").api().update(AttachmentWrite.document("4",m.createObjectNode())).execute().isSuccessful());assertTrue(i.selectedAttachment("4").api().delete().execute().isSuccessful());
            assertTrue(i.selectedBackground("4").api().get().execute().isSuccessful());assertTrue(i.selectedBackground("4").api().update(AttachmentWrite.document("4",m.createObjectNode())).execute().isSuccessful());assertTrue(i.selectedBackground("4").api().delete().execute().isSuccessful());
            assertTrue(i.song("4").api().get().execute().isSuccessful());assertTrue(i.song("4").api().update(SongWrite.document("4",m.createObjectNode())).execute().isSuccessful());assertTrue(i.song("4").api().delete().execute().isSuccessful());
            String base="/services/v2/service_types/1/plans/2/items/3/";String[] names={"arrangement","key","media","selected_attachment","selected_background","song"};
            for(int j=0;j<names.length;j++){assertEquals("GET "+base+names[j]+"/4/",requests.get(j*3));assertEquals("PATCH "+base+names[j]+"/4/",requests.get(j*3+1));assertEquals("DELETE "+base+names[j]+"/4/",requests.get(j*3+2));}
        } finally {server.stop(0);}
    }
}
