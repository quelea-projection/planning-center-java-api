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
import org.quelea.planningcenter.model.services.AttachmentType;
import org.quelea.planningcenter.model.services.AttachmentTypeGroup;
import org.quelea.planningcenter.path.services.AttachmentTypePath;
import org.quelea.planningcenter.path.services.AttachmentTypesPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class AttachmentTypesTest {
    @Test void readsAttachmentTypesAndGroupLinkage() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            requests.add(e.getRequestURI().toString());
            String resource = "{\"type\":\"AttachmentType\",\"id\":\"2\",\"attributes\":{\"name\":\"Chord Chart\",\"aliases\":\"chart\",\"built_in\":true,\"exclusions\":\"secret\",\"chord_charts\":true},\"relationships\":{\"attachment_type_group\":{\"data\":{\"type\":\"AttachmentTypeGroup\",\"id\":\"7\"}}}}";
            boolean list = e.getRequestURI().getPath().endsWith("/attachment_types/");
            String response = "{\"data\":" + (list ? "[" + resource + "]" : resource) + ",\"included\":[{\"type\":\"AttachmentTypeGroup\",\"id\":\"7\",\"attributes\":{\"name\":\"Music\",\"readonly\":true}}]}";
            byte[] data = response.getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            AttachmentType type = client.services().attachmentTypes().api().get(Collections.singletonMap("order", "name")).execute().body().get().get(0);
            assertEquals("Chord Chart", type.getName());
            assertEquals("chart", type.getAlises());
            assertEquals(Boolean.TRUE, type.getBuiltIn());
            assertEquals("secret", type.getExclusions());
            assertEquals("Music", type.getAttachmentTypeGroup().getName());
            assertTrue(type.getAttachmentTypeGroup().getReadonly());
            assertEquals("2", client.services().attachmentType("2").api().get().execute().body().get().getId());
            assertEquals("/services/v2/attachment_types/?order=name", requests.get(0));
            assertEquals("/services/v2/attachment_types/2/", requests.get(1));
        } finally { server.stop(0); }
    }
}
