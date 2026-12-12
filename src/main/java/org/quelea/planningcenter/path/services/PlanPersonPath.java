package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
import org.quelea.planningcenter.service.services.PlanPersonService;
/**
 * Navigation and service access for plan person resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class PlanPersonPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public PlanPersonPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link PlanPersonService} interface for this path
     */
    public PlanPersonService api() { return retrofit.create(PlanPersonService.class); }
    /**
     * Navigates to the person path at {@code person/} relative to this path.
     *
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person() { return new PersonPath(RetrofitUtil.appendPath(retrofit, "person/")); }
    /**
     * Navigates to the plan path at {@code plan/} relative to this path.
     *
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath plan() { return new PlanPath(RetrofitUtil.appendPath(retrofit, "plan/")); }
    /**
     * Navigates to the team path at {@code team/} relative to this path.
     *
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
    /**
     * Navigates to the plan times path at {@code plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath planTimes() { return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "plan_times/")); }
    /**
     * Navigates to the plan times path at {@code declined_plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath declinedPlanTimes() { return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "declined_plan_times/")); }
    /**
     * Navigates to the plan time path at {@code plan_times/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath planTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "plan_times/" + id + "/")); }
    /**
     * Navigates to the plan time path at {@code declined_plan_times/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath declinedPlanTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "declined_plan_times/" + id + "/")); }
    /**
     * Navigates to the person path at {@code person/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "person/" + id + "/")); }
    /**
     * Navigates to the plan path at {@code plan/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath plan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "plan/" + id + "/")); }
    /**
     * Navigates to the team path at {@code team/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/" + id + "/")); }
    /**
     * Navigates to the plan person times path at {@code plan_person_times/} relative to this path.
     *
     * @return the plan person times path scoped to the resulting URL
     */
    public PlanPersonTimesPath times() { return new PlanPersonTimesPath(RetrofitUtil.appendPath(retrofit, "plan_person_times/")); }
    /**
     * Navigates to the plan person time path at {@code plan_person_times/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan person time path scoped to the resulting URL
     */
    public PlanPersonTimePath time(String id) { return new PlanPersonTimePath(RetrofitUtil.appendPath(retrofit, "plan_person_times/" + id + "/")); }
}
