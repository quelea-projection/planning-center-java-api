package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Arrangement;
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

/**
 * Retrofit operations for arrangement.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see ArrangementWrite
 */
public interface ArrangementService {
    /**
     * Replaces all tags assigned to this arrangement.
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
     * Performs the archive operation.
     *
     * <p>HTTP POST <code>archive</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning the raw response body
     */
    @POST("archive") Call<ResponseBody> archive();
    /**
     * Calls the URL listed by the reference. The same reference says restoration
     * must use unscoped arrangements, so server behavior requires verification.
     *
     * @return an unexecuted call returning the raw response body, which must be closed
     */
    @POST("unarchive") Call<ResponseBody> unarchive();
    /**
     * Retrieves the arrangement.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    Call<JSONAPIDocument<Arrangement>> get();
    /**
     * Retrieves the arrangement.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Arrangement>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the arrangement.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Arrangement>> update(@Body RequestBody document);
    /**
     * Updates the arrangement.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Arrangement>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") Call<Void> delete();
}
