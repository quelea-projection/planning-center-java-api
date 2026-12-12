package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.FolderWrite;
import static org.junit.jupiter.api.Assertions.*;

class GroupFolderAndNestedAssociationsTest {
    @Test void readsAndWritesNestedFoldersAndReadsOtherAssociations() throws Exception {
        List<String> requests = new ArrayList<>();
        List<JsonNode> documents = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath(); String method = e.getRequestMethod();
            requests.add(method + " " + e.getRequestURI());
            if (method.equals("POST") || method.equals("PATCH")) documents.add(mapper.readTree(e.getRequestBody()));
            if (method.equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            String type = path.contains("/plan_note_category/") ? "PlanNoteCategory" : path.contains("/split_team_rehearsal_assignments/") ? "Team" : "Folder";
            byte[] data = ("{\"data\":{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":{\"name\":\"Music\"}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(method.equals("POST") ? 201 : 200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Music", c.services().tagGroup("1").api().createFolder(FolderWrite.document(null, mapper.createObjectNode().put("name", "Music"))).execute().body().get().getName());
            assertEquals("Music", c.services().tagGroup("1").folder("3").api().get().execute().body().get().getName());
            assertTrue(c.services().tagGroup("1").folder("3").api().update(FolderWrite.document("3", mapper.createObjectNode().put("name", "New"))).execute().isSuccessful());
            assertTrue(c.services().tagGroup("1").folder("3").api().delete().execute().isSuccessful());
            assertEquals("Music", c.services().serviceType("2").planTemplate("4").note("5").category("3").api().get().execute().body().get().getName());
            assertEquals("Music", c.services().serviceType("2").planTime("4").rehearsalAssignment("5").team("3").api().get().execute().body().get().getName());
            assertEquals("POST /services/v2/tag_groups/1/folder", requests.get(0));
            assertEquals("GET /services/v2/tag_groups/1/folder/3/", requests.get(1));
            assertEquals("PATCH /services/v2/tag_groups/1/folder/3/", requests.get(2));
            assertEquals("DELETE /services/v2/tag_groups/1/folder/3/", requests.get(3));
            assertEquals("GET /services/v2/service_types/2/plan_templates/4/notes/5/plan_note_category/3/", requests.get(4));
            assertEquals("GET /services/v2/service_types/2/plan_times/4/split_team_rehearsal_assignments/5/team/3/", requests.get(5));
            assertEquals("Folder", documents.get(0).at("/data/type").asText());
            assertEquals("3", documents.get(1).at("/data/id").asText());
            assertEquals("New", documents.get(1).at("/data/attributes/name").asText());
        } finally { server.stop(0); }
    }
}
