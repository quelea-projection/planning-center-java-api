package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.path.services.PlanTemplatePath;
import org.quelea.planningcenter.service.services.ItemWrite;
import org.quelea.planningcenter.service.services.PlanPersonWrite;
import static org.junit.jupiter.api.Assertions.*;

class PlanTemplateMembersAndItemsTest {
    @Test void readsCreatesUpdatesAndDeletesTemplateItemsAndMembers() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            boolean itemPath = path.contains("/items/");
            boolean list = exchange.getRequestMethod().equals("GET") && (path.endsWith("/items/") || path.endsWith("/team_members/"));
            String resource = itemPath ? "{\"type\":\"Item\",\"id\":\"3\",\"attributes\":{\"title\":\"Welcome\"}}" : "{\"type\":\"PlanPerson\",\"id\":\"4\",\"attributes\":{\"name\":\"Alex\",\"status\":\"C\"}}";
            byte[] data = ("{\"data\":" + (list ? "[" + resource + "]" : resource) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            PlanTemplatePath template = client.services().serviceType("1").planTemplate("2");
            ObjectMapper mapper = new ObjectMapper();
            assertEquals("Welcome", template.items().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getTitle());
            assertEquals("Welcome", template.item("3").api().get(Collections.singletonMap("fields[Item]", "title")).execute().body().get().getTitle());
            assertTrue(template.items().api().create(ItemWrite.document(null, mapper.createObjectNode().put("title", "Welcome"))).execute().isSuccessful());
            assertTrue(template.item("3").api().update(ItemWrite.document("3", mapper.createObjectNode().put("title", "Changed"))).execute().isSuccessful());
            assertTrue(template.item("3").api().delete().execute().isSuccessful());
            assertEquals("Alex", template.teamMembers().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getName());
            assertEquals("C", template.teamMember("4").api().get(Collections.singletonMap("fields[PlanPerson]", "status")).execute().body().get().getStatus());
            assertTrue(template.teamMembers().api().create(PlanPersonWrite.document(null, mapper.createObjectNode().put("person_id", "5")), Collections.singletonMap("include", "person")).execute().isSuccessful());
            assertTrue(template.teamMember("4").api().update(PlanPersonWrite.document("4", mapper.createObjectNode().put("status", "C")), Collections.singletonMap("include", "person")).execute().isSuccessful());
            assertTrue(template.teamMember("4").api().delete().execute().isSuccessful());
            String prefix = "/services/v2/service_types/1/plan_templates/2/";
            assertTrue(requests.get(0).startsWith("GET " + prefix + "items/?"));
            assertTrue(requests.get(0).contains("per_page=10"));
            assertEquals("GET " + prefix + "items/3/?fields%5BItem%5D=title", requests.get(1));
            assertEquals("POST " + prefix + "items/", requests.get(2));
            assertEquals("Item", mapper.readTree(bodies.get(2)).at("/data/type").asText());
            assertEquals("Changed", mapper.readTree(bodies.get(3)).at("/data/attributes/title").asText());
            assertEquals("DELETE " + prefix + "items/3/", requests.get(4));
            assertEquals("GET " + prefix + "team_members/?per_page=10", requests.get(5));
            assertEquals("GET " + prefix + "team_members/4/?fields%5BPlanPerson%5D=status", requests.get(6));
            assertEquals("POST " + prefix + "team_members/?include=person", requests.get(7));
            assertEquals("5", mapper.readTree(bodies.get(7)).at("/data/attributes/person_id").asText());
            assertEquals("PATCH " + prefix + "team_members/4/?include=person", requests.get(8));
            assertEquals("DELETE " + prefix + "team_members/4/", requests.get(9));
        } finally { server.stop(0); }
    }
}
