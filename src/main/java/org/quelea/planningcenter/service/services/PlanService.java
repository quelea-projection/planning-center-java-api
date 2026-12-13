package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.model.services.PlanImportMetadata;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.ApiResponseBody;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.PATCH;
import org.quelea.planningcenter.http.annotation.DELETE;

/**
 * HTTP operations for plan.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see PlanWrite
 */
public interface PlanService {

    /**
     * Retrieves the plan.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    ApiCall<JSONAPIDocument<Plan>> get();
    /**
     * Retrieves the plan.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<Plan>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the plan.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Plan>> update(@Body ApiRequestBody document);
    /**
     * Updates the plan.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Plan>> update(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") ApiCall<Void> delete();
    /**
     * Requests automatic scheduling for a team on this plan.
     *
     * <p>{@link PlanAutoschedule#document(long)} builds the published example,
     * but that example uses a singular {@code relationship} key. Its actual
     * server behavior has not been verified; callers may supply a different
     * body. The response is deliberately returned as raw JSON rather than a
     * typed resource. Close a non-null response body after reading it.</p>
     *
     * <p>HTTP POST <code>autoschedule</code>, relative to the URL of this service.</p>
     * @param document autoschedule action request body
     * @return an unexecuted call returning the raw response body
     */
    @POST("autoschedule") ApiCall<ApiResponseBody> autoschedule(@Body ApiRequestBody document);
    /**
     * Applies a source plan or plan template to this existing plan.
     *
     * <p>The action may copy items, notes, team members and needed positions,
     * according to the supplied options. The API also supports additional
     * target plans, which it processes asynchronously. The response describes
     * the import outcome. Required permissions depend on the source, target
     * and selected options; consult the
     * <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan">Plan reference</a>
     * before sending the request.</p>
     *
     * <p>HTTP POST <code>import</code>, relative to the URL of this service.</p>
     * @param document caller-provided JSON:API action document with source and copy options
     * @return an unexecuted call returning import metadata
     */
    @POST("import") ApiCall<JSONAPIDocument<PlanImportMetadata>> importPlan(@Body ApiRequestBody document);
    /**
     * Reorders items on this plan in one request.
     *
     * <p>HTTP POST <code>item_reorder</code>, relative to the URL of this service.</p>
     * @param document ordered item IDs; use {@link PlanItemReorder#sequence(java.util.List)} to build the body
     * @return an unexecuted call; the documented success response has no body
     */
    @POST("item_reorder") ApiCall<Void> reorderItems(@Body ApiRequestBody document);
}
