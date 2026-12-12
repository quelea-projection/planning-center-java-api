package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.Response;

/** Read-only, deliberately redacted checks for unresolved Services routes. */
final class ServicesReadProbe {
    private static final ObjectMapper JSON = new ObjectMapper();
    private ServicesReadProbe() { }

    static List<String> run(PlanningCenterClient client) throws IOException {
        try {
            List<String> results = new ArrayList<>();
            try (Response response = client.request("GET", "/services/v2/me", null).execute()) {
                if (response.code() != 200) throw new IOException("Authentication failed");
            }
            inspect(client, "chat", results);
            inspect(client, "chats", results);
            inspect(client, "plans", results);
            return results;
        } catch (IOException ex) {
            // Parser and network exceptions can contain account data or resource IDs.
            throw new IOException("Services read probe failed; check credentials, permissions and connection");
        }
    }

    private static void inspect(PlanningCenterClient client, String route, List<String> output) throws IOException {
        JsonNode data = null;
        try (Response response = client.request("GET", "/services/v2/" + route + "?per_page=1", null).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                JsonNode root = JSON.readTree(response.body().byteStream());
                data = root == null ? null : root.get("data");
            }
            output.add(route + " collection: HTTP " + response.code() + ", " + shape(data));
        }
        JsonNode resource = data != null && data.isArray() ? (data.size() == 0 ? null : data.get(0)) : data;
        JsonNode id = resource == null ? null : resource.get("id");
        if (id == null || !id.isTextual() || id.asText().isEmpty()) {
            output.add(route + " individual: not checked (no resource ID)");
            return;
        }
        String path = HttpUrl.get("https://api.planningcenteronline.com/").newBuilder()
                .addPathSegments("services/v2/" + route).addPathSegment(id.asText()).build().encodedPath();
        try (Response response = client.request("GET", path, null).execute()) {
            JsonNode result = null;
            if (response.isSuccessful() && response.body() != null) {
                JsonNode root = JSON.readTree(response.body().byteStream());
                result = root == null ? null : root.get("data");
            }
            output.add(route + " individual: HTTP " + response.code() + ", " + shape(result));
        }
    }

    private static String shape(JsonNode data) {
        if (data == null || data.isNull()) return "no data";
        boolean list = data.isArray();
        JsonNode first = list ? (data.size() == 0 ? null : data.get(0)) : data;
        String type = first == null ? "empty" : first.path("type").asText("");
        if (!type.equals("Chat") && !type.equals("Plan") && !type.equals("Organization") && !type.equals("empty")) type = "other";
        return (list ? "array" : "resource") + " (" + type + ")";
    }
}
