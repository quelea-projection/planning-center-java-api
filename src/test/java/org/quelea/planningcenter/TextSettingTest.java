package org.quelea.planningcenter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.service.services.TextSettingWrite;
import static org.junit.jupiter.api.Assertions.*;
class TextSettingTest {
    @Test void readsAndUpdatesTextSettings() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(); byte[] b = new byte[256]; int n;
            while ((n = e.getRequestBody().read(b)) != -1) out.write(b, 0, n);
            requests.add(e.getRequestMethod() + " " + e.getRequestURI() + " " + new String(out.toByteArray(), StandardCharsets.UTF_8));
            String item = "{\"type\":\"TextSetting\",\"id\":\"3\",\"attributes\":{\"display_number\":\"123\",\"reminders_enabled\":true}}";
            boolean list = e.getRequestURI().getPath().endsWith("/text_settings/");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("123", c.services().person("1").textSettings().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getDisplayNumber());
            assertTrue(c.services().person("1").textSetting("3").api().get().execute().body().get().getRemindersEnabled());
            assertTrue(c.services().person("1").textSetting("3").api().update(TextSettingWrite.document("3", new ObjectMapper().createObjectNode().put("reminders_enabled", false))).execute().isSuccessful());
            assertTrue(requests.get(0).startsWith("GET /services/v2/people/1/text_settings/?per_page=10"));
            assertTrue(requests.get(1).startsWith("GET /services/v2/people/1/text_settings/3/"));
            assertTrue(requests.get(2).startsWith("PATCH /services/v2/people/1/text_settings/3/"));
            assertTrue(requests.get(2).contains("\"type\":\"TextSetting\""));
            assertTrue(requests.get(2).contains("\"reminders_enabled\":false"));
        } finally { server.stop(0); }
    }
}
