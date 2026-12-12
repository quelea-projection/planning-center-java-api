package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanTemplate;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * Retrofit operations for plan templates.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see PlanTemplateWrite
 */
public interface PlanTemplatesService {
    /**
     * Retrieves a page of plan template resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<PlanTemplate>>> get();
    /**
     * Retrieves a page of plan template resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param params query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<PlanTemplate>>> get(@QueryMap Map<String, String> params);
    /**
     * Creates a plan template with the supplied name.
     * @param name the template name
     * @return an unexecuted call returning the created template
     */
    default Call<JSONAPIDocument<PlanTemplate>> create(String name) {
        return createDocument(PlanTemplateWrite.name(null, name));
    }
    /**
     * Creates a plan template using the supplied document.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<PlanTemplate>> createDocument(@Body RequestBody document);
    /**
     * Creates a plan template using the supplied document.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<PlanTemplate>> createDocument(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
