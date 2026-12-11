package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.PersonWrite;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class PersonServiceTest {
    @Test void readsAndUpdatesServicesPerson() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            java.io.ByteArrayOutputStream body = new java.io.ByteArrayOutputStream(); byte[] b = new byte[128]; int n;
            while ((n = e.getRequestBody().read(b)) != -1) body.write(b, 0, n);
            requests.add(e.getRequestMethod() + " " + e.getRequestURI().getPath() + " " + new String(body.toByteArray(), StandardCharsets.UTF_8));
            byte[] data = "{\"data\":{\"type\":\"Person\",\"id\":\"3\",\"attributes\":{\"first_name\":\"Alex\"}}}".getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("Alex", client.services().person("3").api().get().execute().body().get().getFirstName());
            assertTrue(client.services().person("3").api().update(PersonWrite.document("3", new ObjectMapper().createObjectNode().put("preferred_app", "services"))).execute().isSuccessful());
            assertTrue(requests.get(1).startsWith("PATCH /services/v2/people/3/ "));
            assertTrue(requests.get(1).contains("\"preferred_app\":\"services\""));
        } finally { server.stop(0); }
    }
}
