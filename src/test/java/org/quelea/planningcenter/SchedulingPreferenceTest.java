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
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.path.services.*;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class SchedulingPreferenceTest {
    @Test void readsHouseholdSchedulingPreferences() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            String path = e.getRequestURI().getPath();
            requests.add(e.getRequestURI().toString());
            boolean list = path.endsWith("/scheduling_preferences/");
            String item = "{\"type\":\"SchedulingPreference\",\"id\":\"3\",\"attributes\":{\"preference\":\"together\"},\"relationships\":{\"household_member\":{\"data\":{\"type\":\"Person\",\"id\":\"4\"}}}}";
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + ",\"included\":[{\"type\":\"Person\",\"id\":\"4\",\"attributes\":{\"first_name\":\"Alex\"}}]}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            SchedulingPreference preference = client.services().person("1").schedulingPreferences().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertEquals("together", preference.getPreference());
            assertEquals("Alex", preference.getHouseholdMember().getFirstName());
            assertEquals("3", client.services().person("1").schedulingPreference("3").api().get().execute().body().get().getId());
            assertTrue(requests.get(0).endsWith("/people/1/scheduling_preferences/?per_page=10"));
            assertTrue(requests.get(1).endsWith("/people/1/scheduling_preferences/3/"));
        } finally { server.stop(0); }
    }
}
