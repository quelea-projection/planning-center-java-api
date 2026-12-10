package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.jasminb.jsonapi.retrofit.JSONAPIConverterFactory;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.*;
import org.quelea.planningcenter.path.services.OrganizationPath;
import retrofit2.Retrofit;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class ServicesIntegrationTest {
    private HttpServer server;
    private OrganizationPath services;
    private final AtomicReference<String> request = new AtomicReference<>();
    @BeforeEach void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            request.set(exchange.getRequestURI().toString());
            String body = "{\"data\":[{\"type\":\"Song\",\"id\":\"42\",\"attributes\":{\"title\":\"Amazing Grace\",\"hidden\":false}}],\"links\":{\"next\":\"http://example.com/next\"}}";
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/vnd.api+json");
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.close();
        });
        server.start();
        Retrofit retrofit = new Retrofit.Builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/services/v2/")
            .addConverterFactory(new JSONAPIConverterFactory(new ObjectMapper().registerModule(new JavaTimeModule()), Song.class, Plan.class, Item.class)).build();
        services = new OrganizationPath(retrofit);
    }
    @AfterEach void stop() { server.stop(0); }
    @Test void readsSongCollectionAndSendsPagination() throws Exception {
        Map<String, String> query = new HashMap<>();
        query.put("offset", "25"); query.put("per_page", "50");
        List<Song> songs = services.songs().api().get(query).execute().body().get();
        assertEquals(1, songs.size());
        assertEquals("42", songs.get(0).getId());
        assertEquals("Amazing Grace", songs.get(0).getTitle());
        assertTrue(request.get().startsWith("/services/v2/songs/"));
        assertTrue(request.get().contains("offset=25"));
        assertTrue(request.get().contains("per_page=50"));
    }
    @Test void nestedPathsRetainIdsAndIncludes() {
        String url = services.serviceType("12").plan("34").items().api().get().request().url().toString();
        assertTrue(url.contains("/services/v2/service_types/12/plans/34/items/"));
        assertTrue(url.contains("include=arrangement"));
        String item = services.serviceType("12").plan("34").item("56").api().get().request().url().toString();
        assertTrue(item.endsWith("/services/v2/service_types/12/plans/34/items/56/"));
    }
    @Test void compoundResponsePopulatesPlanTimes() {
        String json = "{\"data\":{\"type\":\"Plan\",\"id\":\"1\",\"attributes\":{},\"relationships\":{\"plan_times\":{\"data\":[{\"type\":\"PlanTime\",\"id\":\"2\"}]}}},\"included\":[{\"type\":\"PlanTime\",\"id\":\"2\",\"attributes\":{\"name\":\"Sunday\",\"starts_at\":\"2024-01-01T12:00:00Z\"}}]}";
        com.github.jasminb.jsonapi.ResourceConverter converter = new com.github.jasminb.jsonapi.ResourceConverter(new ObjectMapper().registerModule(new JavaTimeModule()), Plan.class, PlanTime.class, Team.class, Person.class, Schedule.class, Contributor.class, Series.class, ServiceType.class, org.quelea.planningcenter.model.services.Folder.class, AttachmentType.class, TimePreferenceOption.class, PlanPerson.class);
        Plan plan = converter.readDocument(json.getBytes(StandardCharsets.UTF_8), Plan.class).get();
        assertEquals("Sunday", plan.getPlanTimes().get(0).getName());
        assertEquals(java.time.Instant.parse("2024-01-01T12:00:00Z"), plan.getPlanTimes().get(0).getStartsAt());
    }
}
