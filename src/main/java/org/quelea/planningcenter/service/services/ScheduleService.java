package org.quelea.planningcenter.service.services;
import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import java.util.Map;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.ApiResponseBody;
import org.quelea.planningcenter.model.services.Schedule;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.Body;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.POST;
import org.quelea.planningcenter.http.annotation.QueryMap;
/**
 * HTTP operations for schedule.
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
    @GET(".") ApiCall<JSONAPIDocument<Schedule>> get();
    /**
     * Retrieves the schedule.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<Schedule>> get(@QueryMap Map<String, String> parameters);
    /**
     * The server accepts an empty JSON object or a partial-accept document.
     *
     * <p>HTTP POST <code>accept</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning the raw response body
     */
    @POST("accept") ApiCall<ApiResponseBody> accept(@Body ApiRequestBody document);
    /**
     * Performs the decline operation.
     *
     * <p>HTTP POST <code>decline</code>, relative to the URL of this service.</p>
     * @param document request body in the format required by this operation
     * @return an unexecuted call returning the raw response body
     */
    @POST("decline") ApiCall<ApiResponseBody> decline(@Body ApiRequestBody document);
}
