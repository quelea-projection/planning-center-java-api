package org.quelea.planningcenter.service.services;
import com.github.jasminb.jsonapi.JSONAPIDocument;
import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.quelea.planningcenter.model.services.Schedule;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
/**
 * Retrofit operations for schedule.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface ScheduleService {
    /**
     * Retrieves the schedule.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Schedule>> get();
    /**
     * Retrieves the schedule.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") Call<JSONAPIDocument<Schedule>> get(@QueryMap Map<String, String> parameters);
    /**
     * The server accepts an empty JSON object or a partial-accept document.
     *
     * <p>HTTP POST <code>accept</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning the raw response body
     */
    @POST("accept") Call<ResponseBody> accept(@Body RequestBody document);
    /**
     * Performs the decline operation.
     *
     * <p>HTTP POST <code>decline</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning the raw response body
     */
    @POST("decline") Call<ResponseBody> decline(@Body RequestBody document);
}
