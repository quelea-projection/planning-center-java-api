package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import org.quelea.planningcenter.http.ApiResponseBody;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PlanAutoschedule;
import org.quelea.planningcenter.http.ApiResponse;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class PlanAutoscheduleTest {
    @Test void sendsDocumentedTeamRelationshipAndKeepsRawResult() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        AtomicReference<String> contentType = new AtomicReference<>();
        AtomicReference<String> body = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            request.set(e.getRequestMethod() + " " + e.getRequestURI().getPath());
            contentType.set(e.getRequestHeaders().getFirst("Content-Type"));
            ByteArrayOutputStream output = new ByteArrayOutputStream(); byte[] buf = new byte[256]; int n;
            while ((n = e.getRequestBody().read(buf)) != -1) output.write(buf, 0, n);
            body.set(new String(output.toByteArray(), StandardCharsets.UTF_8));
            byte[] reply = "{\"data\":[{\"type\":\"PlanPersonAutoscheduleVertex\",\"id\":\"9\"}]}".getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(201, reply.length); e.getResponseBody().write(reply); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ApiResponse<ApiResponseBody> result = client.services().serviceType("1").plan("2").api().autoschedule(PlanAutoschedule.document(17)).execute();
            assertEquals(201, result.code());
            assertEquals("9", new ObjectMapper().readTree(result.body().string()).at("/data/0/id").asText());
            assertEquals("POST /services/v2/service_types/1/plans/2/autoschedule", request.get());
            assertTrue(contentType.get().startsWith("application/vnd.api+json"));
            JsonNode json = new ObjectMapper().readTree(body.get());
            assertEquals("Autoschedule", json.at("/data/type").asText());
            assertTrue(json.at("/data/attributes").isObject());
            assertEquals(0, json.at("/data/attributes").size());
            assertEquals("Team", json.at("/data/relationship/team/data/type").asText());
            assertEquals(17, json.at("/data/relationship/team/data/id").asInt());
            assertTrue(json.at("/data/relationship/team/data/id").isIntegralNumber());
        } finally { server.stop(0); }
    }
}
