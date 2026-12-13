package org.quelea.planningcenter.service.services;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.services.PlanNoteCategory;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * HTTP operations for plan note categories.
 *
 * <p>Obtain an instance from the corresponding path object. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface PlanNoteCategoriesService {
    /**
     * Retrieves a page of plan note category resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") ApiCall<JSONAPIDocument<List<PlanNoteCategory>>> get();
    /**
     * Retrieves a page of plan note category resources.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @param params query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET(".") ApiCall<JSONAPIDocument<List<PlanNoteCategory>>> get(@QueryMap Map<String, String> params);
}
