package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.TagAssignment;
import static org.junit.jupiter.api.Assertions.*;

class TagAssignmentTest {
    @Test void assignsTagsOnAllSupportedResources() throws Exception {
        List<String> paths = new ArrayList<>();
        List<JsonNode> bodies = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            paths.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath());
            bodies.add(mapper.readTree(exchange.getRequestBody()));
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertTrue(client.services().person("1").api().assignTags(TagAssignment.document(Arrays.asList("5", "6"))).execute().isSuccessful());
            assertTrue(client.services().song("2").api().assignTags(TagAssignment.document(Arrays.asList("5", "6"))).execute().isSuccessful());
            assertTrue(client.services().song("2").arrangement("3").api().assignTags(TagAssignment.document(Arrays.asList("5", "6"))).execute().isSuccessful());
            assertTrue(client.services().media("4").api().assignTags(TagAssignment.document(Collections.emptyList())).execute().isSuccessful());
            assertEquals(Arrays.asList("POST /services/v2/people/1/assign_tags", "POST /services/v2/songs/2/assign_tags", "POST /services/v2/songs/2/arrangements/3/assign_tags", "POST /services/v2/media/4/assign_tags"), paths);
            JsonNode data = bodies.get(0).path("data");
            assertEquals("TagAssignment", data.path("type").asText());
            assertEquals(mapper.createObjectNode(), data.path("attributes"));
            assertEquals("Tag", data.at("/relationships/tags/data/0/type").asText());
            assertEquals("5", data.at("/relationships/tags/data/0/id").asText());
            assertEquals("6", data.at("/relationships/tags/data/1/id").asText());
            assertEquals(0, bodies.get(3).at("/data/relationships/tags/data").size());
            assertThrows(NullPointerException.class, () -> TagAssignment.document(null));
            assertThrows(NullPointerException.class, () -> TagAssignment.document(Arrays.asList("1", null)));
        } finally { server.stop(0); }
    }
}
