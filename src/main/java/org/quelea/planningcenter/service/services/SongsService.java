package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import java.util.List;

/**
 * HTTP operations for songs.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see SongWrite
 */
public interface SongsService {

    /**
     * Retrieves a page of song resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".")
    ApiCall<JSONAPIDocument<List<Song>>> get();

    /**
     * Retrieves a page of songs using the supplied query parameters.
     *
     * <p>The documented query keys include {@code where[title]},
     * {@code where[author]}, {@code where[ccli_number]}, {@code where[hidden]}
     * and {@code where[themes]}. Use {@code order} for sorting, for example
     * {@code -title} for reverse title order; {@code per_page} and {@code offset}
     * select a page. Pass the keys as written rather than pre-encoding them:</p>
     * <pre>{@code
     * Map<String, String> query = new HashMap<>();
     * query.put("where[author]", "Example Author");
     * query.put("order", "title");
     * ApiCall<JSONAPIDocument<List<Song>>> call = client.services().songs().api().get(query);
     * }</pre>
     * <p>The call does not run until executed or enqueued. See the
     * <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/song">Song reference</a>
     * for current query and ordering options.</p>
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param paramsMap query parameter names and values
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".")
    ApiCall<JSONAPIDocument<List<Song>>> get(@QueryMap Map<String, String> paramsMap);
    /**
     * Creates a song.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Song>> create(@Body ApiRequestBody document);
    /**
     * Creates a song.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Song>> create(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
}
