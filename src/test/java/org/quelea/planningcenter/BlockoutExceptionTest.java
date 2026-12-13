package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Blockout;
import org.quelea.planningcenter.model.services.BlockoutException;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.model.services.Organization;
import org.quelea.planningcenter.path.services.BlockoutExceptionPath;
import org.quelea.planningcenter.path.services.BlockoutExceptionsPath;
import org.quelea.planningcenter.service.services.BlockoutExceptionWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;
class BlockoutExceptionTest {
    @Test void readsAndCreatesException() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(); byte[] buf = new byte[256]; int n;
            while ((n = e.getRequestBody().read(buf)) != -1) out.write(buf, 0, n);
            String path = e.getRequestURI().getPath(); requests.add(e.getRequestMethod() + " " + e.getRequestURI() + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            String item = "{\"type\":\"BlockoutException\",\"id\":\"5\",\"attributes\":{\"date\":\"2027-01-03\"}}";
            boolean list = path.endsWith("/blockout_exceptions/") && e.getRequestMethod().equals("GET");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            BlockoutExceptionsPath collection = client.services().person("1").blockout("3").exceptions();
            BlockoutExceptionPath exception = client.services().person("1").blockout("3").exception("5");
            assertEquals("2027-01-03", collection.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getDate());
            assertEquals("2027-01-03", exception.api().get().execute().body().get().getDate());
            assertTrue(collection.api().create(BlockoutExceptionWrite.document(null, new ObjectMapper().createObjectNode().put("date", "2027-01-03"))).execute().isSuccessful());
            assertTrue(requests.get(0).contains("/blockout_exceptions/?per_page=10"));
            assertTrue(requests.get(1).contains("/blockout_exceptions/5/"));
            assertTrue(requests.get(2).startsWith("POST /services/v2/people/1/blockouts/3/blockout_exceptions/"));
            assertTrue(requests.get(2).contains("\"type\":\"BlockoutException\""));
            assertTrue(requests.get(2).contains("\"date\":\"2027-01-03\""));
        } finally { server.stop(0); }
    }
}
