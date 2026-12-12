package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.Person;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
import retrofit2.http.PATCH;
/**
 * Retrofit operations for person.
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
    @POST("collapse_service_types") Call<Void> collapseServiceTypes(@Body RequestBody document);
    /**
     * Performs the expand service types operation.
     *
     * <p>HTTP POST <code>expand_service_types</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call with no response body
     */
    @POST("expand_service_types") Call<Void> expandServiceTypes(@Body RequestBody document);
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
    @POST("assign_tags") Call<Void> assignTags(@Body RequestBody document);
    /**
     * Retrieves the person.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Person>> get();
    /**
     * Retrieves the person.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Person>> get(@QueryMap Map<String, String> parameters);
    /**
     * Updates the person.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Person>> update(@Body RequestBody document);
    /**
     * Updates the person.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<Person>> update(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
