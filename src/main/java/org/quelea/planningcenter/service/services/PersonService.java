package org.quelea.planningcenter.service.services;
import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.PATCH;
/**
 * HTTP operations for person.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see PersonWrite
 */
public interface PersonService {
    /**
     * Performs the collapse service types operation.
     *
     * <p>HTTP POST <code>collapse_service_types</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call with no response body
     */
    @POST("collapse_service_types") ApiCall<Void> collapseServiceTypes(@Body ApiRequestBody document);
    /**
     * Performs the expand service types operation.
     *
     * <p>HTTP POST <code>expand_service_types</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call with no response body
     */
    @POST("expand_service_types") ApiCall<Void> expandServiceTypes(@Body ApiRequestBody document);
    /**
     * Replaces all tags assigned to this person.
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
     * Retrieves the person.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<Person>> get();
    /**
     * Retrieves the person.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<Person>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the person.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Person>> update(@Body ApiRequestBody document);
    /**
     * Updates the person.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") ApiCall<JSONAPIDocument<Person>> update(@Body ApiRequestBody document, @QueryMap Map<String, String> parameters);
}
