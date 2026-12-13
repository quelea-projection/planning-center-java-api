package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.ReportTemplate;
import org.quelea.planningcenter.path.services.ReportTemplatePath;
import org.quelea.planningcenter.path.services.ReportTemplatesPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class ReportTemplateTest {
    @Test void readsReportTemplatesAndIndividualReport() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            paths.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().toString());
            String template = "{\"type\":\"ReportTemplate\",\"id\":\"17\",\"attributes\":{\"body\":\"Hello\",\"default\":true,\"title\":\"Plan\",\"type\":\"ReportPlan\"}}";
            boolean list = exchange.getRequestURI().getPath().endsWith("/report_templates/");
            byte[] body = ("{\"data\":" + (list ? "[" + template + "]" : template) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Map<String, String> params = new LinkedHashMap<>();
            params.put("filter", "plans"); params.put("per_page", "10");
            ReportTemplate result = client.services().reportTemplates().api().get(params).execute().body().get().get(0);
            assertEquals("17", result.getId());
            assertEquals("Plan", result.getTitle());
            assertEquals("ReportPlan", result.getReportType());
            assertEquals(Boolean.TRUE, result.getDefaultTemplate());
            assertEquals("Hello", client.services().reportTemplate("17").api().get().execute().body().get().getBody());
            assertEquals("GET /services/v2/report_templates/?filter=plans&per_page=10", paths.get(0));
            assertEquals("GET /services/v2/report_templates/17/", paths.get(1));
        } finally { server.stop(0); }
    }
}
