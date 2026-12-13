package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.ApiResponseBody;
import org.quelea.planningcenter.model.services.EmailTemplate;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.DELETE;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.PATCH;
import org.quelea.planningcenter.http.annotation.POST;

/**
 * HTTP operations for email template.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see EmailTemplateWrite
 */
public interface EmailTemplateService {
    /**
     * Retrieves the email template.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<EmailTemplate>> get();
    /**
     * Updates the email template.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<EmailTemplate>> update(@Body ApiRequestBody document);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") ApiCall<Void> delete();
    /**
     * Renders the template for a person; returns the unmodified action response.
     *
     * <p>HTTP POST <code>render</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning the raw response body
     */
    @POST("render") ApiCall<ApiResponseBody> render(@Body ApiRequestBody document);
}
