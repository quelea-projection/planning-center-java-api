package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Arrangement;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import java.util.List;
import java.util.Map;
import retrofit2.http.QueryMap;

/**
 * Retrofit operations for arrangements.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see ArrangementWrite
 */
public interface ArrangementsService {
    /**
     * Retrieves a page of arrangement resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".")
    Call<JSONAPIDocument<List<Arrangement>>> get();
    /**
     * Retrieves a page of arrangement resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param params query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".")
    Call<JSONAPIDocument<List<Arrangement>>> get(@QueryMap Map<String, String> params);
    /**
     * Creates an arrangement.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<Arrangement>> create(@Body RequestBody document);
    /**
     * Creates an arrangement.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<Arrangement>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
