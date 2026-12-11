package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.TeamWrite;
import static org.junit.jupiter.api.Assertions.*;

class TeamWriteTest {
    @Test void createsServiceTypeTeamWithAssignableFieldsAndRelationships() throws Exception {
        List<String> requests = new ArrayList<>();
        List<JsonNode> bodies = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            if (exchange.getRequestMethod().equals("POST")) bodies.add(mapper.readTree(exchange.getRequestBody()));
            String item = "{\"type\":\"Team\",\"id\":\"3\",\"attributes\":{\"name\":\"Music\",\"schedule_to\":\"time\"},\"relationships\":{\"service_types\":{\"data\":[{\"type\":\"ServiceType\",\"id\":\"1\"}]}}}";
            boolean list = exchange.getRequestMethod().equals("GET") && exchange.getRequestURI().getPath().endsWith("/teams/");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ObjectNode attributes = mapper.createObjectNode().put("name", "Music").put("schedule_to", "time").put("assigned_directly", true);
            ObjectNode relationships = mapper.createObjectNode();
            ObjectNode serviceType = relationships.putObject("service_types").putArray("data").addObject();
            serviceType.put("type", "ServiceType"); serviceType.put("id", "1");
            assertEquals("Music", c.services().serviceType("1").teams().api().create(TeamWrite.document(attributes, relationships), Collections.singletonMap("include", "service_types")).execute().body().get().getName());
            assertEquals("time", c.services().teams().api().get(Collections.singletonMap("where[name]", "Music")).execute().body().get().get(0).getScheduleTo());
            assertEquals("3", c.services().team("3").api().get(Collections.singletonMap("include", "service_types")).execute().body().get().getId());
            assertEquals("POST /services/v2/service_types/1/teams/?include=service_types", requests.get(0));
            assertEquals("GET /services/v2/teams/?where%5Bname%5D=Music", requests.get(1));
            assertEquals("GET /services/v2/teams/3/?include=service_types", requests.get(2));
            assertEquals("Team", bodies.get(0).at("/data/type").asText());
            assertTrue(bodies.get(0).at("/data/attributes/assigned_directly").asBoolean());
            assertEquals("time", bodies.get(0).at("/data/attributes/schedule_to").asText());
            assertEquals("ServiceType", bodies.get(0).at("/data/relationships/service_types/data/0/type").asText());
            assertEquals("1", bodies.get(0).at("/data/relationships/service_types/data/0/id").asText());
            assertThrows(NullPointerException.class, () -> TeamWrite.document(null));
        } finally { server.stop(0); }
    }
}
