package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.PersonTeamPositionAssignment;
import retrofit2.Call;
import retrofit2.http.*;
/**
 * Retrofit operations for person team position assignments.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see PersonTeamPositionAssignmentWrite
 */
public interface PersonTeamPositionAssignmentsService {
    /**
     * Retrieves a page of person team position assignment resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<PersonTeamPositionAssignment>>> get();
    /**
     * Retrieves a page of person team position assignment resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<PersonTeamPositionAssignment>>> get(@QueryMap Map<String, String> parameters);
    /**
     * Creates a person team position assignment.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> create(@Body RequestBody document);
    /**
     * Creates a person team position assignment.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<PersonTeamPositionAssignment>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves the person team position assignment.
     *
     * <p>HTTP GET <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}/") Call<JSONAPIDocument<PersonTeamPositionAssignment>> get(@Path("id") String id);
    /**
     * Retrieves the person team position assignment.
     *
     * <p>HTTP GET <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}/") Call<JSONAPIDocument<PersonTeamPositionAssignment>> get(@Path("id") String id, @QueryMap Map<String, String> parameters);
    /**
     * Updates the person team position assignment.
     *
     * <p>HTTP PATCH <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH("{id}/") Call<JSONAPIDocument<PersonTeamPositionAssignment>> update(@Path("id") String id, @Body RequestBody document, @QueryMap Map<String, String> parameters);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call with no response body
     */
    @DELETE("{id}/") Call<Void> delete(@Path("id") String id);
    /**
     * Filters by preferred time IDs; include filter=time_preference_options in parameters.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param optionIds value of the <code>time_preference_option_ids[]</code> query parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<PersonTeamPositionAssignment>>> getByTimePreferences(@Query("time_preference_option_ids[]") List<String> optionIds, @QueryMap Map<String, String> parameters);
}
