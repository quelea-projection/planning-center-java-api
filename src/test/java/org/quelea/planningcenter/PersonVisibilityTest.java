package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.ServiceTypeVisibility;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class PersonVisibilityTest {
    @Test void collapsesAndExpandsServiceTypesWithDocumentedRelationships() throws Exception {
        List<String> paths = new ArrayList<>();
        List<JsonNode> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            paths.add(e.getRequestMethod() + " " + e.getRequestURI().getPath());
            ByteArrayOutputStream output = new ByteArrayOutputStream(); byte[] b = new byte[256]; int n;
            while ((n = e.getRequestBody().read(b)) != -1) output.write(b, 0, n);
            bodies.add(new ObjectMapper().readTree(new String(output.toByteArray(), StandardCharsets.UTF_8)));
            e.sendResponseHeaders(204, -1); e.close();
        });server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            org.quelea.planningcenter.service.services.PersonService service = client.services().person("9").api();
            assertTrue(service.collapseServiceTypes(ServiceTypeVisibility.collapse(Arrays.asList("1", "2"))).execute().isSuccessful());
            assertTrue(service.expandServiceTypes(ServiceTypeVisibility.expand(Collections.emptyList())).execute().isSuccessful());
            assertEquals(Arrays.asList("POST /services/v2/people/9/collapse_service_types", "POST /services/v2/people/9/expand_service_types"), paths);
            assertEquals("CollapseServiceTypes", bodies.get(0).at("/data/type").asText());
            assertEquals("ServiceType", bodies.get(0).at("/data/relationships/service_type/data/0/type").asText());
            assertEquals("1", bodies.get(0).at("/data/relationships/service_type/data/0/id").asText());
            assertEquals("2", bodies.get(0).at("/data/relationships/service_type/data/1/id").asText());
            assertEquals("ExpandServiceTypes", bodies.get(1).at("/data/type").asText());
            assertEquals(0, bodies.get(1).at("/data/relationships/service_type/data").size());
            assertThrows(NullPointerException.class, () -> ServiceTypeVisibility.collapse(null));
            assertThrows(NullPointerException.class, () -> ServiceTypeVisibility.expand(Arrays.asList("1", null)));
        } finally {server.stop(0);}
    }
}
