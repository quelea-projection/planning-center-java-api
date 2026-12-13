package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Media;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import java.util.List;

/**
 * HTTP operations for media collections.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see MediaWrite
 */
public interface MediasService {

    /**
     * Retrieves a page of media resources.
     *
     * <p>HTTP GET <code>?include=attachments</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("?include=attachments")
    ApiCall<JSONAPIDocument<List<Media>>> get();

    /**
     * Lists media resources using a copy of the supplied query parameters.
     * If {@code include} is absent, requests {@code attachments}. The supplied
     * map is not modified.
     * @param paramsMap query parameters, including an optional custom {@code include}
     * @return an unexecuted call returning one page
     * @throws NullPointerException if {@code paramsMap} is null
     */
    default ApiCall<JSONAPIDocument<List<Media>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "attachments");
        return getWithParams(params);
    }

    /**
     * Retrieves a page of media resources.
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
    ApiCall<JSONAPIDocument<List<Media>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    /**
     * Creates a media resource.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Media>> create(@Body ApiRequestBody document);
    /**
     * Creates a media resource.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Media>> create(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
}
