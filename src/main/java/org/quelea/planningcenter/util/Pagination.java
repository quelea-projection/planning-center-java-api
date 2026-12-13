package org.quelea.planningcenter.util;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.jsonapi.Link;
import org.quelea.planningcenter.http.ApiUrl;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.ApiResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/** Opt-in synchronous traversal of Planning Center offset-paginated collections. */
public final class Pagination {
    private Pagination() { }

    /**
     * Fetches every page of a collection and combines its data in order.
     *
     * <p>The request function is called once per page with a fresh mutable copy
     * of the query parameters. The initial map is not modified. For subsequent
     * pages, the offset and, when present, {@code per_page} are taken from the
     * response's {@code next} link; other query parameters remain as supplied.
     * The next link must resolve to the same origin and path as the current
     * request, apart from a trailing slash. Its numeric offset must differ from
     * the current offset and from any previously followed next offset. Missing next links end
     * the traversal. An empty collection returns an empty list.
     *
     * <p>This method blocks while each request executes and keeps all results in
     * memory. It closes error bodies from unsuccessful responses. For example:
     * <pre>{@code
     * List<Song> songs = Pagination.getAll(Collections.emptyMap(),
     *         parameters -> client.services().songs().api().get(parameters));
     * }</pre>
     *
     * @param <T> the resource type in each page
     * @param parameters initial query parameters, including any desired filters
     * @param request creates a new call for the supplied page parameters
     * @return all resources returned by the traversed pages, in page order
     * @throws IOException on a request failure, unsuccessful HTTP response, missing
     *         response data, invalid next link, or missing or repeated next offset
     * @throws NullPointerException if {@code parameters} or {@code request} is null
     */
    public static <T> List<T> getAll(Map<String, String> parameters,
            Function<Map<String, String>, ApiCall<JSONAPIDocument<List<T>>>> request) throws IOException {
        Map<String, String> params = new HashMap<>(parameters);
        Set<String> visited = new HashSet<>();
        List<T> result = new ArrayList<>();
        while (true) {
            ApiResponse<JSONAPIDocument<List<T>>> response = request.apply(new HashMap<>(params)).execute();
            if (!response.isSuccessful()) {
                if (response.errorBody() != null) response.errorBody().close();
                throw new IOException("Page request failed with HTTP " + response.code());
            }
            JSONAPIDocument<List<T>> document = response.body();
            if (document == null || document.get() == null) throw new IOException("Page response has no data");
            result.addAll(document.get());
            Link next = document.getLinks() == null ? null : document.getLinks().getNext();
            if (next == null || next.getHref() == null) return result;
            ApiUrl current = response.raw().request().url();
            ApiUrl target = current.resolve(next.getHref());
            if (target == null || !target.scheme().equals(current.scheme()) || !target.host().equals(current.host())
                    || target.port() != current.port() || !samePath(target.encodedPath(), current.encodedPath())) {
                throw new IOException("Invalid next page link");
            }
            String offset = target.queryParameter("offset");
            if (offset == null || !offset.matches("[0-9]+") || !visited.add(offset)
                    || offset.equals(params.get("offset"))) throw new IOException("Invalid or repeated page offset");
            params.put("offset", offset);
            String perPage = target.queryParameter("per_page");
            if (perPage != null) params.put("per_page", perPage);
        }
    }

    private static boolean samePath(String first, String second) {
        return stripTrailingSlash(first).equals(stripTrailingSlash(second));
    }

    private static String stripTrailingSlash(String path) {
        return path.length() > 1 && path.endsWith("/") ? path.substring(0, path.length() - 1) : path;
    }
}
