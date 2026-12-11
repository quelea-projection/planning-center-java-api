package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.auth.*;
import org.quelea.planningcenter.model.services.Song;
import org.quelea.planningcenter.util.Pagination;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class PaginationTest {
    @Test void followsNextOffsetAndPreservesFilters() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/services/v2/songs/", exchange -> {
            String query = exchange.getRequestURI().getRawQuery(); requests.add(query);
            boolean second = query != null && query.contains("offset=1");
            String next = second ? "" : ",\"links\":{\"next\":\"?offset=1&per_page=1\"}";
            String json = "{\"data\":[{\"type\":\"Song\",\"id\":\"" + (second ? "2" : "1") + "\",\"attributes\":{\"title\":\"test\"}}]" + next + "}";
            byte[] body = json.getBytes(StandardCharsets.UTF_8); exchange.sendResponseHeaders(200, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            RefreshToken token = new RefreshToken("r"); token.setAccessToken("a"); token.setCreatedAt(Instant.now().getEpochSecond()); token.setExpiresInSeconds(7200);
            PlanningCenterClient client = new PlanningCenterClient(new AuthToken(new ClientDetails("id", "secret"), token), "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Map<String,String> params = new HashMap<>(); params.put("per_page", "1"); params.put("where[title]", "test");
            List<Song> songs = Pagination.getAll(params, client.services().songs().api()::get);
            assertEquals(2, songs.size()); assertEquals("2", songs.get(1).getId());
            assertEquals(2, requests.size()); assertTrue(requests.get(1).contains("where%5Btitle%5D=test")); assertFalse(params.containsKey("offset"));
        } finally { server.stop(0); }
    }
}
