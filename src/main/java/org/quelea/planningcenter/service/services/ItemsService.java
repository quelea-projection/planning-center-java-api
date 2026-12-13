package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Item;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import java.util.List;

/**
 * HTTP operations for items.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see ItemWrite
 */
public interface ItemsService {

    /**
     * Retrieves a page of item resources.
     *
     * <p>HTTP GET <code>?include=arrangement,item_notes,item_times,key,media,selected_attachment,song</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("?include=arrangement,item_notes,item_times,key,media,selected_attachment,song")
    ApiCall<JSONAPIDocument<List<Item>>> get();

    /**
     * Lists item resources using a copy of the supplied query parameters.
     * If {@code include} is absent, requests {@code arrangement,item_notes,item_times,key,media,selected_attachment,song}. The supplied
     * map is not modified.
     * @param paramsMap query parameters, including an optional custom {@code include}
     * @return an unexecuted call returning one page
     * @throws NullPointerException if {@code paramsMap} is null
     */
    default ApiCall<JSONAPIDocument<List<Item>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "arrangement,item_notes,item_times,key,media,selected_attachment,song");
        return getWithParams(params);
    }

    /**
     * Retrieves a page of item resources.
     *
     * <p>Unlike {@link #get(Map)}, this method sends only the supplied query
     * parameters and does not add a default {@code include}. Use it when you
     * want to omit the library's default includes entirely.</p>
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param paramsMap query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".")
    ApiCall<JSONAPIDocument<List<Item>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    /**
     * Creates an item.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Item>> create(@Body ApiRequestBody document);
    /**
     * Creates an item.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Item>> create(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
}
