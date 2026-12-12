package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.ScheduleService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
/**
 * Navigation and service access for schedule resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class SchedulePath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public SchedulePath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the team path at {@code team/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link ScheduleService} interface for this path
     */
    public ScheduleService api() { return retrofit.create(ScheduleService.class); }
    /**
     * Navigates to the plan times path at {@code plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath planTimes() { return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "plan_times/")); }
    /**
     * Navigates to the plan time path at {@code plan_times/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath planTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "plan_times/" + id + "/")); }
    /**
     * Navigates to the plan times path at {@code declined_plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath declinedPlanTimes() { return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "declined_plan_times/")); }
    /**
     * Navigates to the plan time path at {@code declined_plan_times/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath declinedPlanTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "declined_plan_times/" + id + "/")); }
    /**
     * Navigates to the team path at {@code team/} relative to this path.
     *
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
}
