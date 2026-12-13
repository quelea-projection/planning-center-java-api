package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;
import org.quelea.planningcenter.model.services.Item;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.PATCH;
import org.quelea.planningcenter.http.annotation.DELETE;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.ApiResponseBody;
import org.quelea.planningcenter.http.annotation.Path;
import org.quelea.planningcenter.http.annotation.Query;

/**
 * HTTP operations for song.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see SongWrite
 */
public interface SongService {
    /**
     * Replaces all tags assigned to this song.
     *
     * <p>Send the complete desired set; tags omitted from the body are removed.
     * {@link TagAssignment#document(Iterable)} builds the request body, including
     * an empty assignment that clears all tags.</p>
     *
     * <p>HTTP POST <code>assign_tags</code>, relative to the URL of this service.</p>
     * @param document JSON:API tag assignment containing all desired tags
     * @return an unexecuted call with no response body
     */
    @POST("assign_tags") ApiCall<Void> assignTags(@Body ApiRequestBody document);
    /**
     * Requests restoration of an archived arrangement through an inferred unscoped route.
     *
     * <p>The published reference says to use unscoped arrangements when restoring,
     * but its listed action URL uses the scoped path. Neither route's behavior
     * has been verified against a live account. Close a non-null raw response
     * body after reading it. See also {@link ArrangementService#unarchive()}.</p>
     *
     * <p>HTTP POST <code>unscoped_arrangements/{arrangementId}/unarchive</code>, relative to the URL of this service.</p>
     * @param arrangementId value substituted for the <code>arrangementId</code> path parameter
     * @return an unexecuted call returning the raw response body
     */
    @POST("unscoped_arrangements/{arrangementId}/unarchive")
    ApiCall<ApiResponseBody> unarchiveArrangement(@Path("arrangementId") String arrangementId);
    /**
     * Returns the most recently scheduled item for the specified service type.
     *
     * <p>HTTP GET <code>last_scheduled_item</code>, relative to the URL of this service.</p>
     * @param serviceTypeId required service type ID for the {@code service_type} query parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("last_scheduled_item") ApiCall<JSONAPIDocument<Item>> lastScheduledItem(@Query("service_type") String serviceTypeId);
    /**
     * Retrieves the song.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    ApiCall<JSONAPIDocument<Song>> get();
    /**
     * Retrieves the song.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<Song>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the song.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Song>> update(@Body ApiRequestBody document);
    /**
     * Updates the song.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Song>> update(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") ApiCall<Void> delete();
}
