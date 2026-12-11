package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.service.services.PlanTemplateWrite;
import org.quelea.planningcenter.service.services.PlanWrite;
import static org.junit.jupiter.api.Assertions.*;

class ServicesPlanQueryTest {
    @Test void supportsSparseFieldsAndIncludesForPlansAndTemplates() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            boolean template = path.contains("/plan_templates/");
            boolean list = exchange.getRequestMethod().equals("GET") && (path.endsWith("/plans/") || path.endsWith("/plan_templates/"));
            String item = template ? "{\"type\":\"PlanTemplate\",\"id\":\"3\",\"attributes\":{\"name\":\"Sunday\",\"can_view_order\":true}}" : "{\"type\":\"Plan\",\"id\":\"3\",\"attributes\":{\"title\":\"Worship\",\"can_view_order\":true,\"planning_center_url\":\"https://example.com/plan\",\"prefers_order_view\":false,\"public_by_schedule\":true,\"rehearsable\":true}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Plan p = client.services().serviceType("1").plan("3").api().get(Collections.singletonMap("include", "series")).execute().body().get();
            assertEquals(Boolean.TRUE, p.getCanViewOrder());
            assertEquals("https://example.com/plan", p.getPlanningCenterUrl());
            assertEquals(Boolean.FALSE, p.getPrefersOrderView());
            assertEquals(Boolean.TRUE, p.getPublicBySchedule());
            assertEquals(Boolean.TRUE, p.getRehearsable());
            assertTrue(client.services().serviceType("1").plan("3").api().update(PlanWrite.document("3", new ObjectMapper().createObjectNode().put("title", "Worship")), Collections.singletonMap("fields[Plan]", "title")).execute().isSuccessful());
            assertTrue(client.services().serviceType("1").plans().api().create(PlanWrite.document(null, new ObjectMapper().createObjectNode().put("title", "Worship")), Collections.singletonMap("include", "series")).execute().isSuccessful());
            assertEquals("Worship", client.services().serviceType("1").plans().api().getWithParams(Collections.singletonMap("fields[Plan]", "title")).execute().body().get().get(0).getTitle());
            assertEquals("Sunday", client.services().serviceType("1").planTemplate("3").api().get(Collections.singletonMap("fields[PlanTemplate]", "name")).execute().body().get().getName());
            assertTrue(client.services().serviceType("1").planTemplate("3").api().update(PlanTemplateWrite.name("3", "Sunday"), Collections.singletonMap("fields[PlanTemplate]", "name")).execute().isSuccessful());
            assertTrue(client.services().serviceType("1").planTemplates().api().createDocument(PlanTemplateWrite.name(null, "Sunday"), Collections.singletonMap("fields[PlanTemplate]", "name")).execute().isSuccessful());
            assertEquals("GET /services/v2/service_types/1/plans/3/?include=series", requests.get(0));
            assertEquals("PATCH /services/v2/service_types/1/plans/3/?fields%5BPlan%5D=title", requests.get(1));
            assertEquals("POST /services/v2/service_types/1/plans/?include=series", requests.get(2));
            assertEquals("GET /services/v2/service_types/1/plans/?fields%5BPlan%5D=title", requests.get(3));
            assertEquals("GET /services/v2/service_types/1/plan_templates/3/?fields%5BPlanTemplate%5D=name", requests.get(4));
            assertEquals("PATCH /services/v2/service_types/1/plan_templates/3/?fields%5BPlanTemplate%5D=name", requests.get(5));
            assertEquals("POST /services/v2/service_types/1/plan_templates/?fields%5BPlanTemplate%5D=name", requests.get(6));
        } finally { server.stop(0); }
    }
}
