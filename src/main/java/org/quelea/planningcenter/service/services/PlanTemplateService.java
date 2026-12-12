package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanTemplate;
import org.quelea.planningcenter.model.services.PlanImportMetadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Body;
import okhttp3.RequestBody;

/**
 * Retrofit operations for plan template.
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
    @GET(".") Call<JSONAPIDocument<PlanTemplate>> get();
    /**
     * Retrieves the plan template.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<PlanTemplate>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the plan template.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<PlanTemplate>> update(@Body RequestBody document);
    /**
     * Updates the plan template.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<PlanTemplate>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") Call<Void> delete();
    /**
     * Performs the import plan operation.
     *
     * <p>HTTP POST <code>import</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST("import") Call<JSONAPIDocument<PlanImportMetadata>> importPlan(@Body RequestBody document);
    /**
     * Performs the reorder items operation.
     *
     * <p>HTTP POST <code>item_reorder</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call with no response body
     */
    @POST("item_reorder") Call<Void> reorderItems(@Body RequestBody document);
}
