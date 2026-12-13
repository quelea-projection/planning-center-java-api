package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.EmailTemplate;
import org.quelea.planningcenter.model.services.Organization;
import org.quelea.planningcenter.path.services.EmailTemplatePath;
import org.quelea.planningcenter.path.services.EmailTemplatesPath;
import org.quelea.planningcenter.service.services.EmailTemplateWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class EmailTemplateTest {
    @Test void readsWritesAndRendersTemplates() throws Exception {
        List<String> paths = new ArrayList<>();
        List<String> bodies = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            paths.add(e.getRequestMethod() + " " + e.getRequestURI());
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[256]; int n;
            while ((n = e.getRequestBody().read(buffer)) != -1) out.write(buffer, 0, n);
            bodies.add(new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (e.getRequestMethod().equals("DELETE")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            String item = "{\"type\":\"EmailTemplate\",\"id\":\"3\",\"attributes\":{\"subject\":\"Welcome\",\"html_body\":\"Hello\",\"kind\":\"example\"}}";
            String response = path.endsWith("/render") ? "{\"data\":{\"type\":\"EmailTemplateRenderedResponse\",\"id\":\"1\",\"attributes\":{\"body\":\"Hello Alex\"}}}" : "{\"data\":" + (e.getRequestMethod().equals("GET") && path.endsWith("/email_templates/") ? "[" + item + "]" : item) + "}";
            byte[] data = response.getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            EmailTemplatesPath collection = client.services().emailTemplates();
            EmailTemplatePath template = client.services().emailTemplate("3");
            assertEquals("Welcome", collection.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getSubject());
            assertEquals("Hello", template.api().get().execute().body().get().getHtmlBody());
            assertEquals("Welcome", collection.api().create(EmailTemplateWrite.document(null, mapper.createObjectNode().put("subject", "Welcome"))).execute().body().get().getSubject());
            assertTrue(template.api().update(EmailTemplateWrite.document("3", mapper.createObjectNode().put("html_body", "Hi"))).execute().isSuccessful());
            assertTrue(template.api().render(EmailTemplateWrite.render("5", "text")).execute().body().string().contains("Hello Alex"));
            assertTrue(template.api().delete().execute().isSuccessful());
            assertEquals("GET /services/v2/email_templates/?per_page=10", paths.get(0));
            assertEquals("GET /services/v2/email_templates/3/", paths.get(1));
            assertEquals("POST /services/v2/email_templates/", paths.get(2));
            assertEquals("PATCH /services/v2/email_templates/3/", paths.get(3));
            assertEquals("POST /services/v2/email_templates/3/render", paths.get(4));
            assertEquals("DELETE /services/v2/email_templates/3/", paths.get(5));
            assertEquals("EmailTemplate", mapper.readTree(bodies.get(2)).at("/data/type").asText());
            assertEquals("3", mapper.readTree(bodies.get(3)).at("/data/id").asText());
            assertEquals("text", mapper.readTree(bodies.get(4)).at("/data/attributes/format").asText());
            assertEquals("Person", mapper.readTree(bodies.get(4)).at("/data/relationships/person/data/type").asText());
            assertEquals("5", mapper.readTree(bodies.get(4)).at("/data/relationships/person/data/id").asText());
            assertThrows(IllegalArgumentException.class, () -> EmailTemplateWrite.render("5", "xml"));
        } finally { server.stop(0); }
    }
}
