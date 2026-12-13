package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Media;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.PATCH;
import org.quelea.planningcenter.http.annotation.DELETE;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.ApiResponseBody;

/**
 * HTTP operations for media.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see MediaWrite
 */
public interface MediaService {
    /**
     * Replaces all tags assigned to this media resource.
     *
     * <p>Send the complete desired set; tags omitted from the body are removed.
     * {@link TagAssignment#document(Iterable)} builds the request body, including
     * an empty assignment that clears all tags.</p>
     *
     * <p>HTTP POST <code>assign_tags</code>, relative to the URL of this service.</p>
     * @param document JSON:API tag assignment containing all desired tags
     * @return an unexecuted call with no response body
     */
    @POST("assign_tags") ApiCall<Void> assignTags(@Body ApiRequestBody document);

    /**
     * Archives immediately, or at the optional time in a MediaArchive document.
     *
     * <p>HTTP POST <code>archive</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning the raw response body
     */
    @POST("archive") ApiCall<ApiResponseBody> archive(@Body ApiRequestBody document);
    /**
     * Performs the archive operation.
     *
     * <p>HTTP POST <code>archive</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning the raw response body
     */
    @POST("archive") ApiCall<ApiResponseBody> archive();
    /**
     * Performs the unarchive operation.
     *
     * <p>HTTP POST <code>unarchive</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning the raw response body
     */
    @POST("unarchive") ApiCall<ApiResponseBody> unarchive();

    /**
     * Retrieves the media.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".")
    ApiCall<JSONAPIDocument<Media>> get();
    /**
     * Retrieves the media.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<Media>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the media.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Media>> update(@Body ApiRequestBody document);
    /**
     * Updates the media.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Media>> update(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") ApiCall<Void> delete();
}
