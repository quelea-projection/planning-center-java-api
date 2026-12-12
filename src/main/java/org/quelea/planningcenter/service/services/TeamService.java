package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.Team;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.Map;
import retrofit2.http.POST;
/**
 * Retrofit operations for team.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface TeamService {
    /**
     * Retrieves the team.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Team>> get();
    /**
     * Retrieves the team.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Team>> get(@QueryMap Map<String, String> parameters);
    /**
     * Performs the archive operation.
     *
     * <p>HTTP POST <code>archive</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning the raw response body
     */
    @POST("archive") Call<ResponseBody> archive();
    /**
     * Performs the unarchive operation.
     *
     * <p>HTTP POST <code>unarchive</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning the raw response body
     */
    @POST("unarchive") Call<ResponseBody> unarchive();
}
