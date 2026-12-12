package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.TeamWrite;
import static org.junit.jupiter.api.Assertions.*;

class OrganizationTeamCreateTest {
    @Test void sendsTeamCreationAtOrganizationScopeAsDocumentedInOpenApi() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        AtomicReference<JsonNode> body = new AtomicReference<>();
        ObjectMapper mapper = new ObjectMapper();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            request.set(e.getRequestMethod() + " " + e.getRequestURI());
            body.set(mapper.readTree(e.getRequestBody()));
            byte[] response = "{\"data\":{\"type\":\"Team\",\"id\":\"3\",\"attributes\":{\"name\":\"Music\"}}}".getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(201, response.length); e.getResponseBody().write(response); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ObjectNode attributes = mapper.createObjectNode().put("name", "Music");
            attributes.putArray("service_type_ids").add(1);
            assertEquals("Music", client.services().teams().api().create(TeamWrite.document(attributes), Collections.singletonMap("fields[Team]", "name")).execute().body().get().getName());
            assertEquals("POST /services/v2/teams/?fields%5BTeam%5D=name", request.get());
            assertEquals("Team", body.get().at("/data/type").asText());
            assertEquals(1, body.get().at("/data/attributes/service_type_ids/0").asInt());
        } finally { server.stop(0); }
    }
}
