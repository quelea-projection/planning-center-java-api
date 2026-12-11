package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class WebhooksApiTest {
    @Test void readsOrganizationAndAvailableEvents() throws Exception {
        AtomicReference<String> request = new AtomicReference<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            request.set(exchange.getRequestURI().toString());
            String data = exchange.getRequestURI().getPath().contains("available_events")
                ? "[{\"type\":\"AvailableEvent\",\"id\":\"1\",\"attributes\":{\"name\":\"people.v2.events.person.updated\",\"action\":\"updated\"}}]"
                : "{\"type\":\"Organization\",\"id\":\"7\",\"attributes\":{}}";
            byte[] bytes = ("{\"data\":" + data + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("7", client.webhooks().organization().execute().body().get().getId());
            assertEquals("updated", client.webhooks().availableEvents(Collections.singletonMap("per_page", "20")).execute().body().get().get(0).getAction());
            assertEquals("/webhooks/v2/available_events?per_page=20", request.get());
        } finally { server.stop(0); }
    }
    @Test void managesSubscriptionsWithoutLoggingSecrets() throws Exception {
        java.util.List<String> requests = new java.util.ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI().getPath());
            if (exchange.getRequestMethod().equals("DELETE")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            String item = "{\"type\":\"WebhookSubscription\",\"id\":\"3\",\"attributes\":{\"name\":\"people.v2.events.person.updated\",\"active\":true,\"authenticity_secret\":\"sensitive\"}}";
            boolean list = exchange.getRequestMethod().equals("GET") && exchange.getRequestURI().getPath().endsWith("/webhook_subscriptions");
            byte[] bytes = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            org.quelea.planningcenter.model.webhooks.WebhookSubscription subscription = client.webhooks().subscriptions().execute().body().get().get(0);
            assertEquals("sensitive", subscription.getAuthenticitySecret()); assertFalse(subscription.toString().contains("sensitive"));
            okhttp3.RequestBody body = okhttp3.RequestBody.create("{\"data\":{\"type\":\"WebhookSubscription\",\"attributes\":{\"active\":true}}}", okhttp3.MediaType.get("application/vnd.api+json"));
            assertEquals("3", client.webhooks().subscription("3").execute().body().get().getId());
            assertTrue(client.webhooks().createSubscription(body).execute().isSuccessful());
            assertTrue(client.webhooks().updateSubscription("3", body).execute().isSuccessful());
            try (okhttp3.ResponseBody response = client.webhooks().rotateSecret("3").execute().body()) { assertNotNull(response); }
            assertTrue(client.webhooks().deleteSubscription("3").execute().isSuccessful());
            assertEquals("PATCH /webhooks/v2/webhook_subscriptions/3", requests.get(3));
            assertEquals("POST /webhooks/v2/webhook_subscriptions/3/rotate_secret", requests.get(4));
        } finally { server.stop(0); }
    }
}
