package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.quelea.planningcenter.http.ApiMediaType;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.ApiResponseBody;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.http.ApiResponse;
import static org.junit.jupiter.api.Assertions.*;

class ServiceTypeCreatePlansTest {
    @Test void forwardsCallerDocumentAndPreservesActionResultAndFailure() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> documents = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            documents.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            byte[] body = (requests.size() == 1 ? "{\"created\":2}" : "{\"errors\":[{\"detail\":\"invalid\"}]}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(requests.size() == 1 ? 201 : 422, body.length);
            exchange.getResponseBody().write(body); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            String input = "{\"count\":2,\"copy_items\":true,\"team_ids\":[3,4]}";
            ApiRequestBody body = ApiRequestBody.create(input, ApiMediaType.get("application/vnd.api+json"));
            ApiResponse<ApiResponseBody> success = c.services().serviceType("1").api().createPlans(body).execute();
            assertEquals(201, success.code());
            assertEquals("{\"created\":2}", success.body().string());
            ApiResponse<ApiResponseBody> failure = c.services().serviceType("1").api().createPlans(body).execute();
            assertEquals(422, failure.code());
            assertTrue(failure.errorBody().string().contains("invalid"));
            assertEquals("POST /services/v2/service_types/1/create_plans", requests.get(0));
            assertEquals(input, documents.get(0));
            assertEquals(input, documents.get(1));
        } finally { server.stop(0); }
    }
}
