package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Attachment;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.DELETE;
import retrofit2.http.Path;
import retrofit2.http.POST;
import retrofit2.http.Body;
import okhttp3.RequestBody;
import retrofit2.http.QueryMap;
import java.util.Map;
import java.util.List;

/**
 * Retrofit operations for attachments.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see AttachmentWrite
 */
public interface AttachmentsService {

    /**
     * Retrieves a page of attachment resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".")
    Call<JSONAPIDocument<List<Attachment>>> get();

    /**
     * Retrieves a page of attachment resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param paramsMap query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".")
    Call<JSONAPIDocument<List<Attachment>>> get(@QueryMap Map<String, String> paramsMap);
    /**
     * Creates an attachment.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<Attachment>> create(@Body RequestBody document);
    /**
     * Creates an attachment.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<Attachment>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves the attachment.
     *
     * <p>HTTP GET <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}/") Call<JSONAPIDocument<Attachment>> getById(@Path("id") String id);
    /**
     * Retrieves the attachment.
     *
     * <p>HTTP GET <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}/") Call<JSONAPIDocument<Attachment>> getById(@Path("id") String id, @QueryMap Map<String, String> parameters);
    /**
     * Updates the attachment.
     *
     * <p>HTTP PATCH <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH("{id}/") Call<JSONAPIDocument<Attachment>> updateById(@Path("id") String id, @Body RequestBody document);
    /**
     * Updates the attachment.
     *
     * <p>HTTP PATCH <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH("{id}/") Call<JSONAPIDocument<Attachment>> updateById(@Path("id") String id, @Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call with no response body
     */
    @DELETE("{id}/") Call<Void> deleteById(@Path("id") String id);
}
