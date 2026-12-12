package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.ServiceType;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

/**
 * Retrofit operations for service types.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see ServiceTypeWrite
 */
public interface ServiceTypesService {

    /**
     * Retrieves a page of service type resources.
     *
     * <p>HTTP GET <code>?include=time_preference_options</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("?include=time_preference_options")
    Call<JSONAPIDocument<List<ServiceType>>> get();

    /**
     * Lists service type resources using a copy of the supplied query parameters.
     * If {@code include} is absent, requests {@code time_preference_options}. The supplied
     * map is not modified.
     * @param paramsMap query parameters, including an optional custom {@code include}
     * @return an unexecuted call returning one page
     * @throws NullPointerException if {@code paramsMap} is null
     */
    default Call<JSONAPIDocument<List<ServiceType>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "time_preference_options");
        return getWithParams(params);
    }

    /**
     * Retrieves a page of service type resources.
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
    Call<JSONAPIDocument<List<ServiceType>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    /**
     * Creates a service type.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<ServiceType>> create(@Body RequestBody document);
    /**
     * Creates a service type.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<ServiceType>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
