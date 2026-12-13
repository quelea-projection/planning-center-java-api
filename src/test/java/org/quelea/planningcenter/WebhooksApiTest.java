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
            org.quelea.planningcenter.http.ApiRequestBody body = org.quelea.planningcenter.http.ApiRequestBody.create("{\"data\":{\"type\":\"WebhookSubscription\",\"attributes\":{\"active\":true}}}", org.quelea.planningcenter.http.ApiMediaType.get("application/vnd.api+json"));
            assertEquals("3", client.webhooks().subscription("3").execute().body().get().getId());
            assertTrue(client.webhooks().createSubscription(body).execute().isSuccessful());
            assertTrue(client.webhooks().updateSubscription("3", body).execute().isSuccessful());
            try (org.quelea.planningcenter.http.ApiResponseBody response = client.webhooks().rotateSecret("3").execute().body()) { assertNotNull(response); }
            assertTrue(client.webhooks().deleteSubscription("3").execute().isSuccessful());
            assertEquals("PATCH /webhooks/v2/webhook_subscriptions/3", requests.get(3));
            assertEquals("POST /webhooks/v2/webhook_subscriptions/3/rotate_secret", requests.get(4));
        } finally { server.stop(0); }
    }
    @Test void readsEventAndDeliveryHistoryAndCallsActions() throws Exception {
        java.util.List<String> requests = new java.util.ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath(); requests.add(exchange.getRequestMethod() + " " + exchange.getRequestURI());
            if (exchange.getRequestMethod().equals("POST")) { exchange.sendResponseHeaders(204, -1); exchange.close(); return; }
            boolean delivery = path.contains("/deliveries");
            boolean list = path.endsWith("/events") || path.endsWith("/deliveries");
            String item = delivery
                ? "{\"type\":\"Delivery\",\"id\":\"9\",\"attributes\":{\"status\":200,\"timing\":1.5}}"
                : "{\"type\":\"Event\",\"id\":\"8\",\"attributes\":{\"status\":\"delivered\",\"uuid\":\"event-uuid\"}}";
            byte[] bytes = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length); exchange.getResponseBody().write(bytes); exchange.close();
        }); server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            assertEquals("delivered", client.webhooks().events("3", Collections.singletonMap("per_page", "10")).execute().body().get().get(0).getStatus());
            assertEquals("event-uuid", client.webhooks().event("3", "8").execute().body().get().getUuid());
            assertEquals(Integer.valueOf(200), client.webhooks().deliveries("3", "8", Collections.emptyMap()).execute().body().get().get(0).getStatus());
            assertEquals(Double.valueOf(1.5), client.webhooks().delivery("3", "8", "9").execute().body().get().getTiming());
            assertTrue(client.webhooks().ignoreEvent("3", "8").execute().isSuccessful());
            assertTrue(client.webhooks().redeliverEvent("3", "8").execute().isSuccessful());
            assertTrue(requests.get(0).contains("/webhooks/v2/webhook_subscriptions/3/events?per_page=10"));
            assertEquals("POST /webhooks/v2/webhook_subscriptions/3/events/8/redeliver", requests.get(5));
        } finally { server.stop(0); }
    }
}
