package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.SeriesService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;
/**
 * Navigation and service access for series resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class SeriesPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public SeriesPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the plans path at {@code plans/} relative to this path.
     *
     * @return the plans path scoped to the resulting URL
     */
    public PlansPath plans() { return new PlansPath(ApiClientUtil.appendPath(client, "plans/")); }
    /**
     * Navigates to the plan path at {@code plans/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath plan(String id) { return new PlanPath(ApiClientUtil.appendPath(client, "plans/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link SeriesService} interface for this path
     */
    public SeriesService api() { return client.create(SeriesService.class); }
}
