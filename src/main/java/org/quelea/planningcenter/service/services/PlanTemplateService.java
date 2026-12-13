package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanTemplate;
import org.quelea.planningcenter.model.services.PlanImportMetadata;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.PATCH;
import org.quelea.planningcenter.http.annotation.DELETE;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.ApiRequestBody;

/**
 * HTTP operations for plan template.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see PlanTemplateWrite
 */
public interface PlanTemplateService {
    /**
     * Retrieves the plan template.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<PlanTemplate>> get();
    /**
     * Retrieves the plan template.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<PlanTemplate>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the plan template.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<PlanTemplate>> update(@Body ApiRequestBody document);
    /**
     * Updates the plan template.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<PlanTemplate>> update(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") ApiCall<Void> delete();
    /**
     * Applies a source plan or plan template to this existing template.
     *
     * <p>The caller selects which items, people and notes to copy in the action
     * document. Permissions depend on the source, target and selected options;
     * see the <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan_template">PlanTemplate reference</a>.
     * The response contains metadata describing the import outcome.</p>
     *
     * <p>HTTP POST <code>import</code>, relative to the URL of this service.</p>
     * @param document caller-provided JSON:API action document with source and copy options
     * @return an unexecuted call returning import metadata
     */
    @POST("import") ApiCall<JSONAPIDocument<PlanImportMetadata>> importPlan(@Body ApiRequestBody document);
    /**
     * Reorders items on this template in one request.
     *
     * <p>HTTP POST <code>item_reorder</code>, relative to the URL of this service.</p>
     * @param document ordered item IDs; use {@link PlanItemReorder#sequence(java.util.List)} to build the body
     * @return an unexecuted call; the documented success response has no body
     */
    @POST("item_reorder") ApiCall<Void> reorderItems(@Body ApiRequestBody document);
}
