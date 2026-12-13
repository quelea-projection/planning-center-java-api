package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.path.services.*;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;
class SignupsTest {
    @Test void readsSignupsAndSheetsAndAcceptsSheet() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestMethod() + " " + e.getRequestURI().toString());
            if (path.endsWith("/accept")) { e.sendResponseHeaders(204, -1); e.close(); return; }
            String type = path.contains("signup_sheet_metadata") ? "SignupSheetMetadata" : path.contains("scheduled_people") ? "ScheduledPerson" : path.contains("signup_sheets") ? "SignupSheet" : "AvailableSignup";
            String attrs = type.equals("AvailableSignup") ? "{\"service_type_name\":\"Worship\",\"signups_available\":true}" : type.equals("SignupSheet") ? "{\"position_name\":\"Keys\",\"sort_date\":\"2026-01-01T00:00:00Z\"}" : type.equals("ScheduledPerson") ? "{\"full_name\":\"Alex\",\"status\":\"C\"}" : "{\"time_name\":\"Sunday\",\"conflicts\":{\"blocked\":true}}";
            boolean list = path.endsWith("/available_signups/") || path.endsWith("/signup_sheets/") || path.endsWith("/scheduled_people/") || path.endsWith("/signup_sheet_metadata/");
            String item = "{\"type\":\"" + type + "\",\"id\":\"3\",\"attributes\":" + attrs + "}";
            byte[] data = ("{\"data\":" + (list ? "["+item+"]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            AvailableSignupPath signup = client.services().person("1").availableSignup("2");
            assertTrue(client.services().person("1").availableSignups().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getSignupsAvailable());
            assertEquals("Worship", signup.api().get().execute().body().get().getServiceTypeName());
            assertEquals("Keys", signup.signupSheets().api().get().execute().body().get().get(0).getPositionName());
            SignupSheetPath sheet = signup.signupSheet("3");
            assertEquals("Keys", sheet.api().get().execute().body().get().getPositionName());
            assertEquals("Alex", sheet.scheduledPeople().api().get().execute().body().get().get(0).getFullName());
            assertEquals("C", sheet.scheduledPerson("4").api().get().execute().body().get().getStatus());
            assertTrue(sheet.metadata().api().get().execute().body().get().get(0).getConflicts().get("blocked").asBoolean());
            assertTrue(sheet.api().accept().execute().isSuccessful());
            assertTrue(requests.get(0).endsWith("/people/1/available_signups/?per_page=10"));
            assertTrue(requests.get(2).endsWith("/available_signups/2/signup_sheets/"));
            assertTrue(requests.get(5).endsWith("/signup_sheets/3/scheduled_people/4/"));
            assertTrue(requests.get(6).endsWith("/signup_sheets/3/signup_sheet_metadata/"));
            assertTrue(requests.get(7).endsWith("POST /services/v2/people/1/available_signups/2/signup_sheets/3/accept"));
        } finally { server.stop(0); }
    }
}
