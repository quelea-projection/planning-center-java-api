package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Organization;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.Path;
import org.quelea.planningcenter.http.annotation.QueryMap;
import org.quelea.planningcenter.http.ApiResponseBody;
import java.util.Map;

/**
 * HTTP operations for organization.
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
    @GET("plans") ApiCall<ApiResponseBody> plans(@QueryMap Map<String, String> parameters);
    /**
     * Raw root plan response, pending confirmation of the documented response type.
     *
     * <p>HTTP GET <code>plans/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning the raw response body
     */
    @GET("plans/{id}") ApiCall<ApiResponseBody> plan(@Path("id") String id, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves the organization.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    ApiCall<JSONAPIDocument<Organization>> get();
}
