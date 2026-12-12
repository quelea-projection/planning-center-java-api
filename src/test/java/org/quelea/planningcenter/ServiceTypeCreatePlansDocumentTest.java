package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.RequestBody;
import okio.Buffer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.ServiceTypeCreatePlans;
import static org.junit.jupiter.api.Assertions.*;

class ServiceTypeCreatePlansDocumentTest {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static JsonNode json(RequestBody body) throws Exception {
        Buffer buffer = new Buffer();
        body.writeTo(buffer);
        return MAPPER.readTree(buffer.readUtf8());
    }

    @Test void sendsStaffExampleWithOrderedTemplatesAndEscapedValues() throws Exception {
        AtomicReference<String> methodAndPath = new AtomicReference<>();
        AtomicReference<String> contentType = new AtomicReference<>();
        AtomicReference<String> request = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            methodAndPath.set(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath());
            contentType.set(exchange.getRequestHeaders().getFirst("Content-Type"));
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            request.set(new String(out.toByteArray(), StandardCharsets.UTF_8));
            byte[] reply = "{\"created\":2}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(201, reply.length);
            exchange.getResponseBody().write(reply); exchange.close();
        });
        server.start();
        try {
            ObjectNode attributes = MAPPER.createObjectNode().put("base_date", "2025-01-05")
                    .put("copy_items", true).put("copy_notes", true).put("copy_people", true)
                    .put("count", 2).put("custom", "quoted \"value\" \\ path");
            RequestBody body = ServiceTypeCreatePlans.document(attributes, "plan\"1", Arrays.asList("template\\1", "template2"));
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals(201, client.services().serviceType("1").api().createPlans(body).execute().code());
            assertEquals("POST /services/v2/service_types/1/create_plans", methodAndPath.get());
            assertTrue(contentType.get().startsWith("application/vnd.api+json"));
            JsonNode data = MAPPER.readTree(request.get()).get("data");
            assertEquals("plan", data.get("type").asText());
            assertEquals(attributes, data.get("attributes"));
            JsonNode relationships = data.get("relationships");
            assertEquals("Plan", relationships.at("/plan/data/type").asText());
            assertEquals("plan\"1", relationships.at("/plan/data/id").asText());
            JsonNode templates = relationships.at("/template/data");
            assertEquals(2, templates.size());
            assertEquals("PlanTemplate", templates.get(0).get("type").asText());
            assertEquals("template\\1", templates.get(0).get("id").asText());
            assertEquals("template2", templates.get(1).get("id").asText());
        } finally { server.stop(0); }
    }

    @Test void distinguishesOmittedAndEmptyRelationshipsAndRejectsNullInputs() throws Exception {
        ObjectNode attributes = MAPPER.createObjectNode().put("count", 1);
        JsonNode relationships = json(ServiceTypeCreatePlans.document(attributes, null, null)).at("/data/relationships");
        assertTrue(relationships.isObject());
        assertEquals(0, relationships.size());
        relationships = json(ServiceTypeCreatePlans.document(attributes, null, Collections.emptyList())).at("/data/relationships");
        assertTrue(relationships.at("/template/data").isArray());
        assertEquals(0, relationships.at("/template/data").size());
        assertFalse(relationships.has("plan"));
        assertThrows(NullPointerException.class, () -> ServiceTypeCreatePlans.document(null, null, null));
        assertThrows(NullPointerException.class, () -> ServiceTypeCreatePlans.document(attributes, null, Arrays.asList("1", null)));
    }
}
