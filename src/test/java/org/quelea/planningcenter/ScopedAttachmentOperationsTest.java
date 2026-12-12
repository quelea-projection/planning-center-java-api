package org.quelea.planningcenter;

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
import org.quelea.planningcenter.service.services.AttachmentWrite;
import org.quelea.planningcenter.service.services.AttachmentsService;
import static org.junit.jupiter.api.Assertions.*;

class ScopedAttachmentOperationsTest {
    @Test void readsAndWritesIndividualAttachmentsThroughDocumentedCollections() throws Exception {
        List<String> requests = new ArrayList<>();
        List<String> documents = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int count;
            while ((count = exchange.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, count);
            documents.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            byte[] response = "{\"data\":{\"type\":\"Attachment\",\"id\":\"5\",\"attributes\":{\"filename\":\"chart.pdf\"}}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, response.length); exchange.getResponseBody().write(response); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            List<AttachmentsService> scopes = Arrays.asList(
                c.services().media("1").attachments().api(),
                c.services().serviceType("2").attachments().api(),
                c.services().serviceType("2").plan("3").attachments().api(),
                c.services().serviceType("2").plan("3").allAttachments().api(),
                c.services().serviceType("2").plan("3").item("4").attachments().api(),
                c.services().song("6").attachments().api(),
                c.services().song("6").arrangement("7").attachments().api(),
                c.services().song("6").arrangement("7").key("8").attachments().api());
            List<String> paths = Arrays.asList(
                "/media/1/attachments/", "/service_types/2/attachments/", "/service_types/2/plans/3/attachments/",
                "/service_types/2/plans/3/all_attachments/", "/service_types/2/plans/3/items/4/attachments/",
                "/songs/6/attachments/", "/songs/6/arrangements/7/attachments/", "/songs/6/arrangements/7/keys/8/attachments/");
            ObjectMapper mapper = new ObjectMapper();
            for (int i = 0; i < scopes.size(); i++) {
                AttachmentsService scope = scopes.get(i);
                String path = "/services/v2" + paths.get(i);
                assertEquals("chart.pdf", scope.getById("5", Collections.singletonMap("fields[Attachment]", "filename")).execute().body().get().getFilename());
                assertTrue(scope.updateById("5", AttachmentWrite.document("5", mapper.createObjectNode().put("filename", "new.pdf")), Collections.singletonMap("fields[Attachment]", "filename")).execute().isSuccessful());
                assertTrue(scope.deleteById("5").execute().isSuccessful());
                assertEquals("GET " + path + "5/?fields%5BAttachment%5D=filename", requests.get(3 * i));
                assertEquals("PATCH " + path + "5/?fields%5BAttachment%5D=filename", requests.get(3 * i + 1));
                assertEquals("DELETE " + path + "5/", requests.get(3 * i + 2));
                assertEquals("new.pdf", mapper.readTree(documents.get(3 * i + 1)).at("/data/attributes/filename").asText());
            }
            for (int i = 0; i < scopes.size(); i++) {
                if (i == 3) continue; // OpenAPI does not define creation on all_attachments.
                assertTrue(scopes.get(i).create(AttachmentWrite.document(null, mapper.createObjectNode().put("remote_link", "https://example.test/chart")), Collections.singletonMap("fields[Attachment]", "filename")).execute().isSuccessful());
                assertEquals("POST /services/v2" + paths.get(i) + "?fields%5BAttachment%5D=filename", requests.get(requests.size() - 1));
            }
        } finally { server.stop(0); }
    }
}
