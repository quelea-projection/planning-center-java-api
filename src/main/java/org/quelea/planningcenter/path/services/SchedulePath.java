package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.ScheduleService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;
/**
 * Navigation and service access for schedule resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class SchedulePath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public SchedulePath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the team path at {@code team/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team(String id) { return new TeamPath(ApiClientUtil.appendPath(client, "team/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link ScheduleService} interface for this path
     */
    public ScheduleService api() { return client.create(ScheduleService.class); }
    /**
     * Navigates to the plan times path at {@code plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath planTimes() { return new PlanTimesPath(ApiClientUtil.appendPath(client, "plan_times/")); }
    /**
     * Navigates to the plan time path at {@code plan_times/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath planTime(String id) { return new PlanTimePath(ApiClientUtil.appendPath(client, "plan_times/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan times path at {@code declined_plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath declinedPlanTimes() { return new PlanTimesPath(ApiClientUtil.appendPath(client, "declined_plan_times/")); }
    /**
     * Navigates to the plan time path at {@code declined_plan_times/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath declinedPlanTime(String id) { return new PlanTimePath(ApiClientUtil.appendPath(client, "declined_plan_times/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team path at {@code team/} relative to this path.
     *
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team() { return new TeamPath(ApiClientUtil.appendPath(client, "team/")); }
}
