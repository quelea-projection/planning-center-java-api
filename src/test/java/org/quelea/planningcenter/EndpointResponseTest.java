package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Key;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class EndpointResponseTest {
    @Test void serviceEndpointsDeserializeDocumentedResourceShapes() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath(); String type; String attrs; boolean collection;
            if (path.endsWith("/songs/1/")) { type = "Song"; attrs = "\"title\":\"Song\""; collection = false; }
            else if (path.endsWith("/arrangements/")) { type = "Arrangement"; attrs = "\"name\":\"Original\""; collection = true; }
            else if (path.endsWith("/keys/")) { type = "Key"; attrs = "\"name\":\"C\",\"alternate_keys\":\"D\""; collection = true; }
            else if (path.endsWith("/plan_times/")) { type = "PlanTime"; attrs = "\"name\":\"Service\",\"starts_at\":\"2024-01-01T12:00:00Z\""; collection = true; }
            else { type = "PlanPerson"; attrs = "\"name\":\"Alex\",\"status\":\"C\""; collection = true; }
            String resource = "{\"type\":\"" + type + "\",\"id\":\"1\",\"attributes\":{" + attrs + "}}";
            byte[] bytes = ("{\"data\":" + (collection ? "[" + resource + "]" : resource) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Song", client.services().song("1").api().get().execute().body().get().getTitle());
            assertEquals("Original", client.services().song("1").arrangements().api().get().execute().body().get().get(0).getName());
            assertEquals(Collections.singletonList("D"), client.services().song("1").arrangement("1").keys().api().get().execute().body().get().get(0).getAlternateKeys());
            assertEquals("Service", client.services().serviceType("1").plan("1").planTimes().api().get().execute().body().get().get(0).getName());
            assertEquals("Alex", client.services().serviceType("1").plan("1").teamMembers().api().get().execute().body().get().get(0).getName());
        } finally { server.stop(0); }
    }
    @Test void alternateKeysPreserveStringAndObjectRepresentations() throws Exception {
        ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
        Key key = mapper.readValue("{\"alternate_keys\":[\"D\",{\"name\":\"Higher\",\"key\":\"E\"}]}", Key.class);
        assertEquals("D", key.getAlternateKeys().get(0));
        assertEquals("E", mapper.readTree(key.getAlternateKeys().get(1)).get("key").asText());
        assertNull(mapper.readValue("{\"alternate_keys\":null}", Key.class).getAlternateKeys());
    }
}
