package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.service.services.PlanPersonService;
/**
 * Navigation and service access for plan person resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class PlanPersonPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public PlanPersonPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link PlanPersonService} interface for this path
     */
    public PlanPersonService api() { return client.create(PlanPersonService.class); }
    /**
     * Navigates to the person path at {@code person/} relative to this path.
     *
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person() { return new PersonPath(ApiClientUtil.appendPath(client, "person/")); }
    /**
     * Navigates to the plan path at {@code plan/} relative to this path.
     *
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath plan() { return new PlanPath(ApiClientUtil.appendPath(client, "plan/")); }
    /**
     * Navigates to the team path at {@code team/} relative to this path.
     *
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team() { return new TeamPath(ApiClientUtil.appendPath(client, "team/")); }
    /**
     * Navigates to the plan times path at {@code plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath planTimes() { return new PlanTimesPath(ApiClientUtil.appendPath(client, "plan_times/")); }
    /**
     * Navigates to the plan times path at {@code declined_plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath declinedPlanTimes() { return new PlanTimesPath(ApiClientUtil.appendPath(client, "declined_plan_times/")); }
    /**
     * Navigates to the plan time path at {@code plan_times/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath planTime(String id) { return new PlanTimePath(ApiClientUtil.appendPath(client, "plan_times/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan time path at {@code declined_plan_times/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath declinedPlanTime(String id) { return new PlanTimePath(ApiClientUtil.appendPath(client, "declined_plan_times/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the person path at {@code person/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person(String id) { return new PersonPath(ApiClientUtil.appendPath(client, "person/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan path at {@code plan/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath plan(String id) { return new PlanPath(ApiClientUtil.appendPath(client, "plan/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team path at {@code team/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team(String id) { return new TeamPath(ApiClientUtil.appendPath(client, "team/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan person times path at {@code plan_person_times/} relative to this path.
     *
     * @return the plan person times path scoped to the resulting URL
     */
    public PlanPersonTimesPath times() { return new PlanPersonTimesPath(ApiClientUtil.appendPath(client, "plan_person_times/")); }
    /**
     * Navigates to the plan person time path at {@code plan_person_times/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan person time path scoped to the resulting URL
     */
    public PlanPersonTimePath time(String id) { return new PlanPersonTimePath(ApiClientUtil.appendPath(client, "plan_person_times/" + ApiClientUtil.pathSegment(id) + "/")); }
}
