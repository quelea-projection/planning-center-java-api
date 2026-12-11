package org.quelea.planningcenter.util;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import com.github.jasminb.jsonapi.Link;
import okhttp3.HttpUrl;
import retrofit2.Call;
import retrofit2.Response;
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

    public static <T> List<T> getAll(Map<String, String> parameters,
            Function<Map<String, String>, Call<JSONAPIDocument<List<T>>>> request) throws IOException {
        Map<String, String> params = new HashMap<>(parameters);
        Set<String> visited = new HashSet<>();
        List<T> result = new ArrayList<>();
        while (true) {
            Response<JSONAPIDocument<List<T>>> response = request.apply(new HashMap<>(params)).execute();
            if (!response.isSuccessful()) {
                if (response.errorBody() != null) response.errorBody().close();
                throw new IOException("Page request failed with HTTP " + response.code());
            }
            JSONAPIDocument<List<T>> document = response.body();
            if (document == null || document.get() == null) throw new IOException("Page response has no data");
            result.addAll(document.get());
            Link next = document.getLinks() == null ? null : document.getLinks().getNext();
            if (next == null || next.getHref() == null) return result;
            HttpUrl current = response.raw().request().url();
            HttpUrl target = current.resolve(next.getHref());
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
