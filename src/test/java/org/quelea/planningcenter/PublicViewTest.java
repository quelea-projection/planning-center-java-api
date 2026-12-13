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
import org.quelea.planningcenter.model.services.PublicView;
import org.quelea.planningcenter.path.services.PublicViewPath;
import org.quelea.planningcenter.path.services.PublicViewsPath;
import org.quelea.planningcenter.http.ApiClient;
import static org.junit.jupiter.api.Assertions.*;

class PublicViewTest {
    @Test void readsPublicViewCollectionAndIndividual() throws Exception {
        List<String> requests = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            requests.add(exchange.getRequestURI().toString());
            String view = "{\"type\":\"PublicView\",\"id\":\"3\",\"attributes\":{\"amazon\":false,\"item_descriptions\":true,\"series_and_plan_titles\":true,\"service_times\":true,\"youtube\":true}}";
            byte[] data = ("{\"data\":" + (path.endsWith("/public_view/") ? "[" + view + "]" : view) + "}").getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, data.length); exchange.getResponseBody().write(data); exchange.close();
        });
        server.start();
        try {
            PlanningCenterClient client = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            PublicView result = client.services().serviceType("1").publicViews().api().get(Collections.singletonMap("per_page", "10")).execute().body().get().get(0);
            assertEquals(Boolean.FALSE, result.getAmazon());
            assertEquals(Boolean.TRUE, result.getItemDescriptions());
            assertEquals(Boolean.TRUE, result.getSeriesAndPlanTitles());
            assertEquals(Boolean.TRUE, result.getServiceTimes());
            assertNull(result.getSpotify());
            assertEquals(Boolean.TRUE, client.services().serviceType("1").publicView("3").api().get(Collections.singletonMap("fields[PublicView]", "youtube")).execute().body().get().getYoutube());
            assertEquals("/services/v2/service_types/1/public_view/?per_page=10", requests.get(0));
            assertEquals("/services/v2/service_types/1/public_view/3/?fields%5BPublicView%5D=youtube", requests.get(1));
        } finally { server.stop(0); }
    }
}
