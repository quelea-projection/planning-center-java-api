package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.path.services.FolderPath;
import org.quelea.planningcenter.service.services.FolderWrite;
import org.quelea.planningcenter.service.services.ServiceTypeWrite;
import static org.junit.jupiter.api.Assertions.*;

class NestedFoldersTest {
    @Test void readsAndWritesNestedFoldersAndServiceTypes() throws Exception {
        List<String> requests = new ArrayList<>();
        List<JsonNode> documents = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            String method = e.getRequestMethod();
            requests.add(method + " " + e.getRequestURI());
            if (method.equals("POST") || method.equals("PATCH")) documents.add(mapper.readTree(e.getRequestBody()));
            if (method.equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            boolean service = path.contains("/service_types/");
            boolean list = method.equals("GET") && (path.endsWith("/folders/") || path.endsWith("/service_types/"));
            String type = service ? "ServiceType" : "Folder";
            String item = "{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":{\"name\":\"Music\"}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            FolderPath parent = client.services().folder("1");
            assertEquals("Music", parent.folders().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getName());
            assertTrue(parent.folders().api().create(FolderWrite.document(null, mapper.createObjectNode().put("name", "Music"))).execute().isSuccessful());
            assertEquals("Music", parent.folder("3").api().get().execute().body().get().getName());
            assertTrue(parent.folder("3").api().update(FolderWrite.document("3", mapper.createObjectNode().put("name", "New"))).execute().isSuccessful());
            assertTrue(parent.folder("3").api().delete().execute().isSuccessful());
            assertEquals("Music", parent.serviceTypes().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getName());
            assertTrue(parent.serviceTypes().api().create(ServiceTypeWrite.document(null, mapper.createObjectNode().put("name", "Music"))).execute().isSuccessful());
            assertEquals("Music", parent.serviceType("3").api().get().execute().body().get().getName());
            assertTrue(parent.serviceType("3").api().update(ServiceTypeWrite.document("3", mapper.createObjectNode().put("name", "New"))).execute().isSuccessful());
            assertTrue(parent.serviceType("3").api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("GET /services/v2/folders/1/folders/?per_page=10"));
            assertEquals("POST /services/v2/folders/1/folders/", requests.get(1));
            assertEquals("GET /services/v2/folders/1/folders/3/", requests.get(2));
            assertEquals("PATCH /services/v2/folders/1/folders/3/", requests.get(3));
            assertEquals("DELETE /services/v2/folders/1/folders/3/", requests.get(4));
            assertTrue(requests.get(5).startsWith("GET /services/v2/folders/1/service_types/?per_page=10"));
            assertEquals("POST /services/v2/folders/1/service_types/", requests.get(6));
            assertEquals("GET /services/v2/folders/1/service_types/3/", requests.get(7));
            assertEquals("PATCH /services/v2/folders/1/service_types/3/", requests.get(8));
            assertEquals("DELETE /services/v2/folders/1/service_types/3/", requests.get(9));
            assertEquals("Folder", documents.get(0).at("/data/type").asText());
            assertEquals("3", documents.get(1).at("/data/id").asText());
            assertEquals("ServiceType", documents.get(2).at("/data/type").asText());
            assertEquals("New", documents.get(3).at("/data/attributes/name").asText());
        } finally { server.stop(0); }
    }
}
