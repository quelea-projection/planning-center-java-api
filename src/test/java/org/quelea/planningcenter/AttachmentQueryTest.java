package org.quelea.planningcenter;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.model.services.Attachment;
import static org.junit.jupiter.api.Assertions.*;

class AttachmentQueryTest {
    @Test void sendsSparseFieldsAndBlankPagesAndReadsAdditionalAttributes() throws Exception {
        List<String> paths = new ArrayList<>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", e -> {
            paths.add(e.getRequestURI().toString());
            String item = "{\"type\":\"Attachment\",\"id\":\"3\",\"attributes\":{\"filename\":\"chart.pdf\",\"page_order\":\"1,0,2\",\"attachable_type\":\"Media\",\"content\":\"notes\",\"import_to_item_details\":true,\"licenses_purchased\":10,\"licenses_remaining\":3,\"licenses_used\":7,\"deleted_at\":\"2026-01-01T10:00:00Z\"},\"relationships\":{\"administrator\":{\"data\":{\"type\":\"Person\",\"id\":\"4\"}}}}";
            boolean list = e.getRequestURI().getPath().endsWith("/attachments/") || e.getRequestURI().getPath().endsWith("/all_attachments/");
            byte[] data = ("{\"data\":" + (list ? "[" + item + "]" : item) + ",\"included\":[{\"type\":\"Person\",\"id\":\"4\",\"attributes\":{\"first_name\":\"Alex\"}}]}").getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, data.length); e.getResponseBody().write(data); e.close();
        }); server.start();
        try {
            PlanningCenterClient c = PlanningCenterClient.withPersonalAccessToken("id", "secret", "http://127.0.0.1:" + server.getAddress().getPort() + "/");
            Map<String, String> query = new LinkedHashMap<>(); query.put("blank_pages", "true"); query.put("fields[Attachment]", "page_order,licenses_used");
            Attachment a = c.services().media("1").attachment("3").api().get(query).execute().body().get();
            assertEquals("1,0,2", a.getPageOrder());
            assertEquals("Media", a.getAttachableType());
            assertEquals("notes", a.getContent());
            assertEquals(Boolean.TRUE, a.getImportToItemDetails());
            assertEquals(Integer.valueOf(10), a.getLicensesPurchased());
            assertEquals(Integer.valueOf(3), a.getLicensesRemaining());
            assertEquals(Integer.valueOf(7), a.getLicensesUsed());
            assertEquals("Alex", a.getAdministrator().getFirstName());
            assertEquals("2026-01-01T10:00:00Z", a.getDeletedAt().toString());
            assertEquals("/services/v2/media/1/attachments/3/?blank_pages=true&fields%5BAttachment%5D=page_order%2Clicenses_used", paths.get(0));
            query.clear(); query.put("where[attachable_type]", "Media"); query.put("order", "-filename"); query.put("per_page", "10");
            assertEquals("chart.pdf", c.services().media("1").attachments().api().get(query).execute().body().get().get(0).getFilename());
            assertEquals("/services/v2/media/1/attachments/?where%5Battachable_type%5D=Media&order=-filename&per_page=10", paths.get(1));
            assertEquals("chart.pdf", c.services().serviceType("2").plan("4").allAttachments().api().get().execute().body().get().get(0).getFilename());
            assertEquals("chart.pdf", c.services().serviceType("2").attachments().api().get().execute().body().get().get(0).getFilename());
            assertEquals("/services/v2/service_types/2/plans/4/all_attachments/", paths.get(2));
            assertEquals("/services/v2/service_types/2/attachments/", paths.get(3));
        } finally { server.stop(0); }
    }
}
