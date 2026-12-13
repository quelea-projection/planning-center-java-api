package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.ItemAssignment;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.model.services.TeamPosition;
import org.quelea.planningcenter.path.services.ItemAssignmentPath;
import org.quelea.planningcenter.path.services.ItemAssignmentsPath;
import org.quelea.planningcenter.service.services.ItemAssignmentWrite;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class ItemAssignmentTest {
    @Test void readsCreatesAndDeletesAssignments() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] b = new byte[256]; int n;
            while ((n = exchange.getRequestBody().read(b)) != -1) out.write(b, 0, n);
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI() + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            String type = exchange.getRequestURI().getPath().endsWith("/4/") ? "TeamPosition" : "Person";
            String assignment = "{\"type\":\"ItemAssignment\",\"id\":\"3\",\"attributes\":{\"assignable_type\":\"" + type + "\"},\"relationships\":{\"assignable\":{\"data\":{\"type\":\"" + type + "\",\"id\":\"8\"}}}}";
            boolean list = exchange.getRequestMethod().equals("GET") && exchange.getRequestURI().getPath().endsWith("/item_assignments/");
            byte[] data = ("{\"data\":" + (list ? "[" + assignment + "]" : assignment) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            ItemAssignmentsPath assignments = client.services().serviceType("1").plan("2").item("3").itemAssignments();
            ItemAssignmentPath individual = client.services().serviceType("1").plan("2").item("3").itemAssignment("4");
            ItemAssignment person = assignments.api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertEquals("Person", person.getAssignableType());
            assertTrue(person.getAssignable() instanceof Person);
            assertEquals("8", person.getAssignable().getId());
            ItemAssignment position = individual.api().get().execute().body().get();
            assertTrue(position.getAssignable() instanceof TeamPosition);
            assertEquals("8", position.getAssignable().getId());
            assertTrue(assignments.api().create(ItemAssignmentWrite.document("TeamPosition", "8")).execute().isSuccessful());
            assertTrue(individual.api().delete().execute().isSuccessful());
            assertTrue(requests.get(0).contains("/items/3/item_assignments/?per_page=10"));
            assertTrue(requests.get(1).startsWith("GET /services/v2/service_types/1/plans/2/items/3/item_assignments/4/"));
            assertTrue(requests.get(2).contains("\"assignable_type\":\"TeamPosition\""));
            assertTrue(requests.get(2).contains("\"assignable_id\":\"8\""));
            assertTrue(requests.get(3).startsWith("DELETE /services/v2/service_types/1/plans/2/items/3/item_assignments/4/"));
            assertThrows(IllegalArgumentException.class, () -> ItemAssignmentWrite.document("Other", "8"));
            assertThrows(NullPointerException.class, () -> ItemAssignmentWrite.document("Person", null));
        } finally { server.stop(0); }
    }
}
