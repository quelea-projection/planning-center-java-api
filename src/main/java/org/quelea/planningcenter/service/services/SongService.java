package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Song;
import org.quelea.planningcenter.model.services.Item;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Path;
import retrofit2.http.Query;

/**
 * Retrofit operations for song.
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
    @POST("assign_tags") Call<Void> assignTags(@Body RequestBody document);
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
    Call<ResponseBody> unarchiveArrangement(@Path("arrangementId") String arrangementId);
    /**
     * Returns the most recently scheduled item for the specified service type.
     *
     * <p>HTTP GET <code>last_scheduled_item</code>, relative to the URL of this service.</p>
     * @param serviceTypeId required service type ID for the {@code service_type} query parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("last_scheduled_item") Call<JSONAPIDocument<Item>> lastScheduledItem(@Query("service_type") String serviceTypeId);
    /**
     * Retrieves the song.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    Call<JSONAPIDocument<Song>> get();
    /**
     * Retrieves the song.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Song>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the song.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Song>> update(@Body RequestBody document);
    /**
     * Updates the song.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Song>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") Call<Void> delete();
}
