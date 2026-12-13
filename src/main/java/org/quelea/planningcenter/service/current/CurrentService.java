package org.quelea.planningcenter.service.current;

import org.quelea.planningcenter.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.current.CurrentOrganization;
import org.quelea.planningcenter.model.current.CurrentPerson;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.annotation.GET;
import org.quelea.planningcenter.http.annotation.Path;
import org.quelea.planningcenter.http.annotation.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * HTTP operations for current.
 *
 * <p>Obtain an instance with {@link org.quelea.planningcenter.PlanningCenterClient#current()}. Calls are not executed
 * until {@code execute()} or {@code enqueue()} is invoked. See the package
 * documentation for response and pagination behavior.</p>
 */
public interface CurrentService {
    /**
     * Retrieves organization.
     *
     * <p>HTTP GET <code>.</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET(".") ApiCall<JSONAPIDocument<CurrentOrganization>> organization();
    /**
     * Retrieves organization.
     *
     * <p>HTTP GET <code>{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}") ApiCall<JSONAPIDocument<CurrentOrganization>> organization(@Path("id") String id);
    /**
     * Retrieves me.
     *
     * <p>HTTP GET <code>me</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("me") ApiCall<JSONAPIDocument<CurrentPerson>> me();
    /**
     * Retrieves people.
     *
     * <p>HTTP GET <code>people</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("people") ApiCall<JSONAPIDocument<List<CurrentPerson>>> people();
    /**
     * Retrieves people.
     *
     * <p>HTTP GET <code>people</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("people") ApiCall<JSONAPIDocument<List<CurrentPerson>>> people(@QueryMap Map<String, String> parameters);
    /**
     * Retrieves person.
     *
     * <p>HTTP GET <code>people/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("people/{id}") ApiCall<JSONAPIDocument<CurrentPerson>> person(@Path("id") String id);
    /**
     * Retrieves person organization.
     *
     * <p>HTTP GET <code>people/{id}/organization</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("people/{id}/organization") ApiCall<JSONAPIDocument<CurrentOrganization>> personOrganization(@Path("id") String id);
}
