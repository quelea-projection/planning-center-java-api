package org.quelea.planningcenter.service.services;
import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.TimePreferenceOption;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
/**
 * HTTP operations for time preference option.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface TimePreferenceOptionService {
    /**
     * Retrieves the time preference option.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<TimePreferenceOption>> get();
}
