package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.SongSchedule;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.Map;

/**
 * HTTP operations for song schedule.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface SongScheduleService {
    /**
     * Retrieves the song schedule.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<SongSchedule>> get();
    /**
     * Retrieves the song schedule.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<SongSchedule>> get(@QueryMap Map<String, String> parameters);
}
