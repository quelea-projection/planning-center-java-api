package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanTemplate;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * HTTP operations for plan templates.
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
    @GET(".") ApiCall<JSONAPIDocument<List<PlanTemplate>>> get();
    /**
     * Retrieves a page of plan template resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param params query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") ApiCall<JSONAPIDocument<List<PlanTemplate>>> get(@QueryMap Map<String, String> params);
    /**
     * Creates a plan template with the supplied name.
     * @param name the template name
     * @return an unexecuted call returning the created template
     */
    default ApiCall<JSONAPIDocument<PlanTemplate>> create(String name) {
        return createDocument(PlanTemplateWrite.name(null, name));
    }
    /**
     * Creates a plan template using the supplied document.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<PlanTemplate>> createDocument(@Body ApiRequestBody document);
    /**
     * Creates a plan template using the supplied document.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") ApiCall<JSONAPIDocument<PlanTemplate>> createDocument(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
}
