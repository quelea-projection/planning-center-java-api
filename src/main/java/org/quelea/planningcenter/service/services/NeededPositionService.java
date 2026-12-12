package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import okhttp3.RequestBody;
import org.quelea.planningcenter.model.services.NeededPosition;
import org.quelea.planningcenter.model.services.PlanTime;
import org.quelea.planningcenter.model.services.Team;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import java.util.Map;

/**
 * Retrofit operations for needed position.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see NeededPositionWrite
 */
public interface NeededPositionService {
    /**
     * Retrieves the needed position.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<NeededPosition>> get();
    /**
     * Updates the needed position.
     *
     * <p>HTTP PATCH <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH(".") Call<JSONAPIDocument<NeededPosition>> update(@Body RequestBody document);
    /**
     * Deletes the resource.
     *
     * <p>HTTP DELETE <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call with no response body
     */
    @DELETE(".") Call<Void> delete();
    /**
     * Team and time associations are documented under the series plan path.
     *
     * <p>HTTP GET <code>team</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("team") Call<JSONAPIDocument<Team>> team();
    /**
     * Retrieves team by id.
     *
     * <p>HTTP GET <code>team/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("team/{id}") Call<JSONAPIDocument<Team>> teamById(@Path("id") String id);
    /**
     * Retrieves time.
     *
     * <p>HTTP GET <code>time</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("time") Call<JSONAPIDocument<PlanTime>> time();
    /**
     * Retrieves time by id.
     *
     * <p>HTTP GET <code>time/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("time/{id}") Call<JSONAPIDocument<PlanTime>> timeById(@Path("id") String id);
    /**
     * Retrieves time by id.
     *
     * <p>HTTP GET <code>time/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("time/{id}") Call<JSONAPIDocument<PlanTime>> timeById(@Path("id") String id, @QueryMap Map<String, String> parameters);
    /**
     * Performs the update time by id operation.
     *
     * <p>HTTP PATCH <code>time/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @PATCH("time/{id}") Call<JSONAPIDocument<PlanTime>> updateTimeById(@Path("id") String id, @Body RequestBody document);
    /**
     * Performs the delete time by id operation.
     *
     * <p>HTTP DELETE <code>time/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call with no response body
     */
    @DELETE("time/{id}") Call<Void> deleteTimeById(@Path("id") String id);
}
