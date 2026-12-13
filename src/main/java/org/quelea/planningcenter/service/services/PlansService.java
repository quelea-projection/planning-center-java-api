package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * HTTP operations for plans.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see PlanWrite
 */
public interface PlansService {

    /**
     * Retrieves a page of plan resources.
     *
     * <p>HTTP GET <code>?include=contributors,my_schedules,plan_times,series</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("?include=contributors,my_schedules,plan_times,series")
    ApiCall<JSONAPIDocument<List<Plan>>> get();

    /**
     * Lists plans using a copy of the supplied query parameters. If no
     * {@code include} is provided, requests contributors, my schedules, plan
     * times and series. The supplied map is not modified.
     *
     * @param paramsMap query parameters, including an optional custom {@code include}
     * @return an unexecuted call returning one page of plans
     * @throws NullPointerException if {@code paramsMap} is null
     */
    default ApiCall<JSONAPIDocument<List<Plan>>> get(Map<String, String> paramsMap) {
        Map<String, String> params = new java.util.LinkedHashMap<>(paramsMap);
        params.putIfAbsent("include", "contributors,my_schedules,plan_times,series");
        return getWithParams(params);
    }

    /**
     * Retrieves a page of plan resources.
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
    ApiCall<JSONAPIDocument<List<Plan>>> getWithParams(@QueryMap Map<String, String> paramsMap);
    /**
     * Creates a plan.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Plan>> create(@Body ApiRequestBody document);
    /**
     * Creates a plan.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<Plan>> create(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
}
