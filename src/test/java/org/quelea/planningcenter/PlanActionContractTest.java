package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.PlanImportMetadata;
import org.quelea.planningcenter.service.services.PlanItemReorder;
import org.quelea.planningcenter.http.ApiResponse;
import static org.junit.jupiter.api.Assertions.*;

class PlanActionContractTest {
    @Test void sendsFullImportOptionsAndPreservesErrors() throws Exception {
        List<String> requests = new ArrayList<>(); List<JsonNode> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            ByteArrayOutputStream output = new ByteArrayOutputStream(); byte[] chunk = new byte[256]; int n;
            while ((n = e.getRequestBody().read(chunk)) != -1) output.write(chunk, 0, n);
            requests.add(e.getRequestMethod() + " " + e.getRequestURI().getPath()); bodies.add(new ObjectMapper().readTree(output.toByteArray()));
            boolean forbidden = e.getRequestURI().getPath().contains("plan_templates");
            byte[] reply = (forbidden ? "{\"errors\":[{\"status\":\"403\",\"detail\":\"no permission\"}]}" : "{\"data\":{\"type\":\"PlanImportMetadata\",\"id\":\"1\",\"attributes\":{\"any_plan_people_missing_background_check\":true}}}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(forbidden ? 403 : 201, reply.length); e.getResponseBody().write(reply); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ObjectMapper mapper = new ObjectMapper(); ObjectNode attributes = mapper.createObjectNode();
            attributes.put("source_id", 7).put("copy_items", true).put("copy_people", true).put("copy_notes", false);
            attributes.putArray("team_ids").add(4).add(5); attributes.putArray("additional_target_ids").add(9).add(10);
            ObjectNode root = mapper.createObjectNode(); root.putObject("data").set("attributes", attributes);
            ApiRequestBody document = ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
            ApiResponse<org.quelea.planningcenter.jsonapi.JSONAPIDocument<PlanImportMetadata>> plan = c.services().serviceType("1").plan("2").api().importPlan(document).execute();
            assertEquals(201, plan.code()); assertTrue(plan.body().get().isAnyPlanPeopleMissingBackgroundCheck());
            attributes.remove("additional_target_ids");
            ApiRequestBody templateDocument = ApiRequestBody.create(root.toString(), ApiMediaType.get("application/vnd.api+json"));
            ApiResponse<org.quelea.planningcenter.jsonapi.JSONAPIDocument<PlanImportMetadata>> template = c.services().serviceType("1").planTemplate("3").api().importPlan(templateDocument).execute();
            assertEquals(403, template.code()); assertTrue(template.errorBody().string().contains("no permission"));
            assertEquals("POST /services/v2/service_types/1/plans/2/import", requests.get(0));
            assertEquals("POST /services/v2/service_types/1/plan_templates/3/import", requests.get(1));
            assertEquals(7, bodies.get(0).at("/data/attributes/source_id").asInt());
            assertEquals(5, bodies.get(0).at("/data/attributes/team_ids/1").asInt());
            assertEquals(10, bodies.get(0).at("/data/attributes/additional_target_ids/1").asInt());
            assertTrue(bodies.get(0).at("/data/attributes/copy_people").asBoolean());
            assertFalse(bodies.get(0).at("/data/attributes/copy_notes").asBoolean());
            assertTrue(bodies.get(1).at("/data/attributes/additional_target_ids").isMissingNode());
            assertEquals(5, bodies.get(1).at("/data/attributes/team_ids/1").asInt());
        } finally {server.stop(0);}
    }

    @Test void reorderRetainsOrderAndAllowsEmptySequence() throws Exception {
        List<JsonNode> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> { bodies.add(new ObjectMapper().readTree(e.getRequestBody())); e.sendResponseHeaders(204, -1); e.close(); });server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals(204, c.services().serviceType("1").plan("2").api().reorderItems(PlanItemReorder.sequence(Arrays.asList("5", "1", "3"))).execute().code());
            assertEquals(204, c.services().serviceType("1").planTemplate("3").api().reorderItems(PlanItemReorder.sequence(Collections.emptyList())).execute().code());
            assertEquals("PlanItemReorder", bodies.get(0).at("/data/type").asText());
            assertEquals("5", bodies.get(0).at("/data/attributes/sequence/0").asText());
            assertEquals("1", bodies.get(0).at("/data/attributes/sequence/1").asText());
            assertEquals("3", bodies.get(0).at("/data/attributes/sequence/2").asText());
            assertEquals(0, bodies.get(1).at("/data/attributes/sequence").size());
            assertThrows(NullPointerException.class, () -> PlanItemReorder.sequence(Arrays.asList("1", null)));
        } finally {server.stop(0);}
    }
}
