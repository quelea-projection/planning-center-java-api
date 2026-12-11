package org.quelea.planningcenter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PlanNoteWrite;
import static org.junit.jupiter.api.Assertions.*;
class PlanNoteCoverageTest {
    @Test void readsCreatesUpdatesAndDeletesAcrossPlanAndTemplate() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            requests.add(e.getRequestMethod()+" "+e.getRequestURI().getPath());
            if (e.getRequestMethod().equals("DELETE")) {e.sendResponseHeaders(204,-1);e.close();return;}
            boolean list = e.getRequestMethod().equals("GET") && e.getRequestURI().getPath().endsWith("/notes/");
            String item = "{\"type\":\"PlanNote\",\"id\":\"3\",\"attributes\":{\"content\":\"Welcome\"}}";
            byte[] data = ("{\"data\":"+(list ? "["+item+"]" : item)+"}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200,data.length);e.getResponseBody().write(data);e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id","secret","http://127.0.0.1:"+server.getAddress().getPort()+"/");
            for (int scope=0;scope<2;scope++) {
                org.quelea.planningcenter.path.services.PlanNotesPath notes = scope==0 ? c.services().serviceType("1").plan("2").notes() : c.services().serviceType("1").planTemplate("4").notes();
                org.quelea.planningcenter.path.services.PlanNotePath note = scope==0 ? c.services().serviceType("1").plan("2").note("3") : c.services().serviceType("1").planTemplate("4").note("3");
                assertEquals("Welcome",notes.api().get().execute().body().get().get(0).getContent());
                assertTrue(notes.api().create(PlanNoteWrite.content(null,"Welcome","9")).execute().isSuccessful());
                assertEquals("Welcome",note.api().get().execute().body().get().getContent());
                assertTrue(note.api().update(PlanNoteWrite.content("3","Changed",null)).execute().isSuccessful());
                assertTrue(note.api().delete().execute().isSuccessful());
            }
            assertEquals("GET /services/v2/service_types/1/plans/2/notes/",requests.get(0));
            assertEquals("PATCH /services/v2/service_types/1/plans/2/notes/3/",requests.get(3));
            assertEquals("POST /services/v2/service_types/1/plan_templates/4/notes/",requests.get(6));
            assertEquals("DELETE /services/v2/service_types/1/plan_templates/4/notes/3/",requests.get(9));
        } finally {server.stop(0);}
    }
}
