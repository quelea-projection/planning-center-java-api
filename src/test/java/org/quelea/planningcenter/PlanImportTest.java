package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PlanImportTest {
    @Test void planAndTemplateImportReturnMetadata() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] chunk = new byte[128]; int n;
            while ((n = exchange.getRequestBody().read(chunk)) != -1) body.write(chunk, 0, n);
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath() + " " + new String(body.toByteArray(), StandardCharsets.UTF_8));
            byte[] reply = "{\"data\":{\"type\":\"PlanImportMetadata\",\"id\":\"1\",\"attributes\":{\"any_plan_people_missing_background_check\":true}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, reply.length); exchange.getResponseBody().write(reply); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ApiRequestBody input = ApiRequestBody.create("{\"data\":{\"attributes\":{\"source_id\":7,\"copy_items\":true}}}", ApiMediaType.get("application/vnd.api+json"));
            assertTrue(client.services().serviceType("1").plan("2").api().importPlan(input).execute().body().get().isAnyPlanPeopleMissingBackgroundCheck());
            assertTrue(client.services().serviceType("1").planTemplate("3").api().importPlan(input).execute().body().get().isAnyPlanPeopleMissingBackgroundCheck());
            assertTrue(requests.get(0).startsWith("POST /services/v2/service_types/1/plans/2/import "));
            assertTrue(requests.get(0).contains("\"source_id\":7"));
            assertTrue(requests.get(1).startsWith("POST /services/v2/service_types/1/plan_templates/3/import "));
        } finally { server.stop(0); }
    }
}
