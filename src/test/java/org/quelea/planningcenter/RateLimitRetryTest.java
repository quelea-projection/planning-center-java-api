package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.auth.*;
import org.quelea.planningcenter.util.RateLimitRetry;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;

class RateLimitRetryTest {
    @Test void retriesRateLimitedGetAndHonorsRetryLimit() throws Exception {
        AtomicInteger requests = new AtomicInteger();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            int count = requests.incrementAndGet(); int status = count < 3 ? 429 : 200;
            byte[] body = (status == 429 ? "{\"errors\":[]}" : "{\"data\":{\"type\":\"Organization\",\"id\":\"1\",\"attributes\":{}}}").getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Retry-After", "0"); exchange.sendResponseHeaders(status, body.length); exchange.getResponseBody().write(body); exchange.close();
        }); server.start();
        try {
            RefreshToken token = new RefreshToken("r"); token.setAccessToken("a"); token.setCreatedAt(Instant.now().getEpochSecond()); token.setExpiresInSeconds(7200);
            PlanningCenterClient client = new PlanningCenterClient(new AuthToken(new ClientDetails("id", "secret"), token), "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals(429, RateLimitRetry.execute(client.services().api().get(), 1).code()); assertEquals(2, requests.get());
            requests.set(1);
            assertEquals(200, RateLimitRetry.execute(client.services().api().get(), 1).code()); assertEquals(3, requests.get());
            assertThrows(IllegalArgumentException.class, () -> RateLimitRetry.execute(client.services().api().get(), -1));
        } finally { server.stop(0); }
    }
}
