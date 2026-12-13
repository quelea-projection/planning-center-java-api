package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.AttachmentActivity;
import org.quelea.planningcenter.model.services.Attachment;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import org.quelea.planningcenter.http.annotation.PATCH;
import org.quelea.planningcenter.http.annotation.DELETE;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.POST;

/**
 * HTTP operations for attachment.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see AttachmentWrite
 */
public interface AttachmentService {

    /**
     * Retrieves the attachment.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<Attachment>> get();
    /**
     * Supports sparse fields, includes and blank_pages for page-order responses.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<Attachment>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the attachment.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Attachment>> update(@Body ApiRequestBody document);
    /**
     * Updates the attachment.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Attachment>> update(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") ApiCall<Void> delete();

    /**
     * Performs the open operation.
     *
     * <p>HTTP POST <code>open</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST("open")
    ApiCall<JSONAPIDocument<AttachmentActivity>> open();

    /**
     * Performs the preview operation.
     *
     * <p>HTTP POST <code>preview</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST("preview")
    ApiCall<JSONAPIDocument<AttachmentActivity>> preview();
}
