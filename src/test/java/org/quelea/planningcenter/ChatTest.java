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
import org.quelea.planningcenter.model.services.Chat;
import org.quelea.planningcenter.path.services.ChatPath;
import org.quelea.planningcenter.path.services.ChatsPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class ChatTest {
    @Test void readsChatsWithSparseFields() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            paths.add(exchange.getRequestURI().toString());
            String item = "{\"type\":\"Chat\",\"id\":\"3\",\"attributes\":{\"payload\":\"hello\",\"group_identifiers\":[\"abc\"],\"teams\":[{\"name\":\"Music\"}]}}";
            boolean list = !exchange.getRequestURI().getPath().endsWith("/3/");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            for (String segment : new String[]{"chat", "chats"}) {
                ChatsPath list = segment.equals("chat") ? client.services().chat() : client.services().chats();
                ChatPath single = segment.equals("chat") ? client.services().chat("3") : client.services().chats("3");
                Chat chat = list.api().get(Collections.singletonMap("fields[Chat]", "payload,teams")).execute().body().get().get(0);
                assertEquals("Music", chat.getTeams().get(0).get("name").asText());
                assertEquals("abc", chat.getGroupIdentifiers().get(0).asText());
                assertEquals("hello", single.api().get(Collections.singletonMap("fields[Chat]", "payload")).execute().body().get().getPayload());
            }
            assertTrue(paths.get(0).startsWith("/services/v2/chat/?fields%5BChat%5D=payload"));
            assertEquals("/services/v2/chat/3/?fields%5BChat%5D=payload", paths.get(1));
            assertTrue(paths.get(2).startsWith("/services/v2/chats/?fields%5BChat%5D=payload"));
            assertEquals("/services/v2/chats/3/?fields%5BChat%5D=payload", paths.get(3));
        } finally { server.stop(0); }
    }
}
