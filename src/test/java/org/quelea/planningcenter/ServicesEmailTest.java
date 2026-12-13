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
import org.quelea.planningcenter.model.services.Email;
import org.quelea.planningcenter.path.services.EmailPath;
import org.quelea.planningcenter.path.services.EmailsPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class ServicesEmailTest {
    @Test void readsEmailCollectionAndIndividualEmail() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            String first = "{\"type\":\"Email\",\"id\":\"3\",\"attributes\":{\"address\":\"alex@example.test\",\"primary\":true}}";
            String second = "{\"type\":\"Email\",\"id\":\"4\",\"attributes\":{\"address\":\"work@example.test\",\"primary\":false}}";
            String body = "{\"data\":" + (path.endsWith("/emails/") ? "[" + first + "," + second + "]" : second) + "}";
            byte[] data = body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            List<Email> emails = client.services().person("1").emails().api().get(Collections.singletonMap("per_page", "10")).execute().body().get();
            assertEquals(2, emails.size());
            assertEquals("alex@example.test", emails.get(0).getAddress());
            assertEquals(Boolean.TRUE, emails.get(0).getPrimary());
            Email email = client.services().person("1").email("4").api().get().execute().body().get();
            assertEquals("work@example.test", email.getAddress());
            assertEquals(Boolean.FALSE, email.getPrimary());
            assertEquals("GET /services/v2/people/1/emails/?per_page=10", requests.get(0));
            assertEquals("GET /services/v2/people/1/emails/4/", requests.get(1));
        } finally { server.stop(0); }
    }
}
