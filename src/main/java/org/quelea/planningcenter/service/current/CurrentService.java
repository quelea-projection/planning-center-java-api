package org.quelea.planningcenter.service.current;

import com.github.jasminb.jsonapi.JSONAPIDocument;
import org.quelea.planningcenter.model.current.CurrentOrganization;
import org.quelea.planningcenter.model.current.CurrentPerson;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import java.util.List;
import java.util.Map;

/**
 * Retrofit operations for current.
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
    @GET(".") Call<JSONAPIDocument<CurrentOrganization>> organization();
    /**
     * Retrieves organization.
     *
     * <p>HTTP GET <code>{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("{id}") Call<JSONAPIDocument<CurrentOrganization>> organization(@Path("id") String id);
    /**
     * Retrieves me.
     *
     * <p>HTTP GET <code>me</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("me") Call<JSONAPIDocument<CurrentPerson>> me();
    /**
     * Retrieves people.
     *
     * <p>HTTP GET <code>people</code>, relative to the URL of this service.</p>
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("people") Call<JSONAPIDocument<List<CurrentPerson>>> people();
    /**
     * Retrieves people.
     *
     * <p>HTTP GET <code>people</code>, relative to the URL of this service.</p>
     * @param parameters query parameter names and values to include in the request
     * @return an unexecuted call returning a JSON:API collection document
     */
    @GET("people") Call<JSONAPIDocument<List<CurrentPerson>>> people(@QueryMap Map<String, String> parameters);
    /**
     * Retrieves person.
     *
     * <p>HTTP GET <code>people/{id}</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("people/{id}") Call<JSONAPIDocument<CurrentPerson>> person(@Path("id") String id);
    /**
     * Retrieves person organization.
     *
     * <p>HTTP GET <code>people/{id}/organization</code>, relative to the URL of this service.</p>
     * @param id value substituted for the <code>id</code> path parameter
     * @return an unexecuted call returning a JSON:API resource document
     */
    @GET("people/{id}/organization") Call<JSONAPIDocument<CurrentOrganization>> personOrganization(@Path("id") String id);
}
