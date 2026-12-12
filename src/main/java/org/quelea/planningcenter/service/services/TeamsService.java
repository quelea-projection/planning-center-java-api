package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Team;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.*;
import java.util.List;
import java.util.Map;
/**
 * Retrofit operations for teams.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 *
 * @see TeamWrite
 */
public interface TeamsService {
    /**
     * Retrieves a page of team resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<Team>>> get();
    /**
     * Retrieves a page of team resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<Team>>> get(@QueryMap Map<String, String> parameters);
    /**
     * Create via a service type. The root collection is listed in OpenAPI but not in the vertex reference.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<Team>> create(@Body RequestBody document);
    /**
     * Creates a team.
     *
     * <p>HTTP POST <code>.</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @POST(".") Call<JSONAPIDocument<Team>> create(@Body RequestBody document, @QueryMap Map<String, String> parameters);
}
