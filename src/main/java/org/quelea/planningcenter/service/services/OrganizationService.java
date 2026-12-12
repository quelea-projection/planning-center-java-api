package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Organization;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import okhttp3.ResponseBody;
import java.util.Map;

/**
 * Retrofit operations for organization.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface OrganizationService {

    /**
     * Raw root plans response: the published schema describes Organization resources.
     *
     * <p>HTTP GET <code>plans</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning the raw response body
     */
    @GET("plans") Call<ResponseBody> plans(@QueryMap Map<String, String> parameters);
    /**
     * Raw root plan response, pending confirmation of the documented response type.
     *
     * <p>HTTP GET <code>plans/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning the raw response body
     */
    @GET("plans/{id}") Call<ResponseBody> plan(@Path("id") String id, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves the organization.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    Call<JSONAPIDocument<Organization>> get();
}
