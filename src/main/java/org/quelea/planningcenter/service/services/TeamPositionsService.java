package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.List;
import java.util.Map;
import org.quelea.planningcenter.model.services.TeamPosition;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import retrofit2.http.Path;
/**
 * Retrofit operations for team positions.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface TeamPositionsService {
    /**
     * Retrieves a page of team position resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<TeamPosition>>> get();
    /**
     * Retrieves the team position.
     *
     * <p>HTTP GET <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}/") Call<JSONAPIDocument<TeamPosition>> get(@Path("id") String id);
    /**
     * Retrieves the team position.
     *
     * <p>HTTP GET <code>{id}/</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}/") Call<JSONAPIDocument<TeamPosition>> get(@Path("id") String id, @QueryMap Map<String, String> parameters);
    /**
     * Retrieves a page of team position resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<TeamPosition>>> get(@QueryMap Map<String, String> parameters);
}
