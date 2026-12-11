package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.ServiceType;
import org.quelea.planningcenter.service.services.FolderWrite;
import org.quelea.planningcenter.service.services.ServiceTypeWrite;
import static org.junit.jupiter.api.Assertions.*;

class ServicesFolderServiceTypeQueryTest {
    @Test void supportsSparseFieldsIncludesAndDocumentedItemTypeSettings() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            boolean folder = path.contains("/folders/");
            boolean list = exchange.getRequestMethod().equals("GET") && (path.endsWith("/folders/") || path.endsWith("/service_types/"));
            String item = folder ? "{\"type\":\"Folder\",\"id\":\"3\",\"attributes\":{\"name\":\"Main\"}}" : "{\"type\":\"ServiceType\",\"id\":\"3\",\"attributes\":{\"name\":\"Sunday\",\"scheduled_publish\":true,\"custom_item_types\":[{\"name\":\"Welcome\",\"color\":\"#ffffff\"}],\"standard_item_types\":[{\"name\":\"Song\",\"color\":\"#e8f6df\"}]}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ObjectMapper mapper = new ObjectMapper();
            ServiceType type = client.services().serviceType("3").api().get(Collections.singletonMap("include", "time_preference_options")).execute().body().get();
            assertEquals(Boolean.TRUE, type.getScheduledPublish());
            assertEquals("Welcome", type.getCustomItemTypes().get(0).get("name").asText());
            assertEquals("#e8f6df", type.getStandardItemTypes().get(0).get("color").asText());
            assertTrue(client.services().serviceType("3").api().update(ServiceTypeWrite.document("3", mapper.createObjectNode().put("name", "Sunday")), Collections.singletonMap("fields[ServiceType]", "name")).execute().isSuccessful());
            assertTrue(client.services().serviceTypes().api().create(ServiceTypeWrite.document(null, mapper.createObjectNode().put("name", "Sunday")), Collections.singletonMap("include", "time_preference_options")).execute().isSuccessful());
            assertEquals("Sunday", client.services().serviceTypes().api().getWithParams(Collections.singletonMap("where[name]", "Sunday")).execute().body().get().get(0).getName());
            assertEquals("Main", client.services().folder("3").api().get(Collections.singletonMap("fields[Folder]", "name")).execute().body().get().getName());
            assertTrue(client.services().folder("3").api().update(FolderWrite.document("3", mapper.createObjectNode().put("name", "Main")), Collections.singletonMap("fields[Folder]", "name")).execute().isSuccessful());
            assertTrue(client.services().folders().api().create(FolderWrite.document(null, mapper.createObjectNode().put("name", "Main")), Collections.singletonMap("include", "service_types")).execute().isSuccessful());
            assertEquals("Main", client.services().folders().api().getWithParams(Collections.singletonMap("where[parent_id]", "1")).execute().body().get().get(0).getName());
            assertEquals("GET /services/v2/service_types/3/?include=time_preference_options", requests.get(0));
            assertEquals("PATCH /services/v2/service_types/3/?fields%5BServiceType%5D=name", requests.get(1));
            assertEquals("POST /services/v2/service_types/?include=time_preference_options", requests.get(2));
            assertEquals("GET /services/v2/service_types/?where%5Bname%5D=Sunday", requests.get(3));
            assertEquals("GET /services/v2/folders/3/?fields%5BFolder%5D=name", requests.get(4));
            assertEquals("PATCH /services/v2/folders/3/?fields%5BFolder%5D=name", requests.get(5));
            assertEquals("POST /services/v2/folders/?include=service_types", requests.get(6));
            assertEquals("GET /services/v2/folders/?where%5Bparent_id%5D=1", requests.get(7));
        } finally { server.stop(0); }
    }
}
