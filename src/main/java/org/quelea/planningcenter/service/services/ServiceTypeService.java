package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ServiceType;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/**
 * Retrofit operations for service type.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see ServiceTypeWrite
 */
public interface ServiceTypeService {

    /**
     * Retrieves the service type.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    Call<JSONAPIDocument<ServiceType>> get();
    /**
     * Retrieves the service type.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<ServiceType>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the service type.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<ServiceType>> update(@Body RequestBody document);
    /**
     * Updates the service type.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<ServiceType>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") Call<Void> delete();
    /**
     * Requests creation of multiple plans for this service type.
     *
     * <p>{@link ServiceTypeCreatePlans#document(com.fasterxml.jackson.databind.node.ObjectNode, String, Iterable)}
     * constructs a body based on an example provided by Planning Center staff,
     * including optional source plan and template relationships. The caller
     * may instead supply another body. This operation returns raw JSON; close a
     * non-null response body after reading it.</p>
     *
     * <p>HTTP POST <code>create_plans</code>, relative to the URL of this service.</p>
     * @param document caller-provided action request body
     * @return an unexecuted call returning the raw response body
     */
    @POST("create_plans") Call<ResponseBody> createPlans(@Body RequestBody document);
}
