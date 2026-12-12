package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.quelea.planningcenter.model.services.Live;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;

/**
 * Retrofit operations for live.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see LiveWrite
 */
public interface LiveService {
    /**
     * Retrieves the live.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Live>> get();
    /**
     * Updates the live.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Live>> update(@Body RequestBody document);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") Call<Void> delete();
    /**
     * Performs the go to next item operation.
     *
     * <p>HTTP POST <code>go_to_next_item</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning the raw response body
     */
    @POST("go_to_next_item") Call<ResponseBody> goToNextItem();
    /**
     * Performs the go to previous item operation.
     *
     * <p>HTTP POST <code>go_to_previous_item</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning the raw response body
     */
    @POST("go_to_previous_item") Call<ResponseBody> goToPreviousItem();
    /**
     * Performs the toggle control operation.
     *
     * <p>HTTP POST <code>toggle_control</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning the raw response body
     */
    @POST("toggle_control") Call<ResponseBody> toggleControl();
}
