package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Key;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;

/**
 * Retrofit operations for key.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see KeyWrite
 */
public interface KeyService {
    /**
     * Retrieves the key.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    Call<JSONAPIDocument<Key>> get();
    /**
     * Retrieves the key.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Key>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the key.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Key>> update(@Body RequestBody document);
    /**
     * Updates the key.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Key>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") Call<Void> delete();
}
