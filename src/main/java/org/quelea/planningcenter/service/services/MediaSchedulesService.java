package org.quelea.planningcenter.service.services;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.MediaSchedule;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * Retrofit operations for media schedules.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface MediaSchedulesService {
    /**
     * Retrieves a page of media schedule resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<MediaSchedule>>> get();
    /**
     * Retrieves a page of media schedule resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") Call<JSONAPIDocument<List<MediaSchedule>>> get(@QueryMap Map<String, String> parameters);
}
