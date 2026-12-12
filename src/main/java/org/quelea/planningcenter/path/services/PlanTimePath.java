package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanTimeService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;

/**
 * Navigation and service access for plan time resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class PlanTimePath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public PlanTimePath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the split team rehearsal assignments path at {@code split_team_rehearsal_assignments/} relative to this path.
     *
     * @return the split team rehearsal assignments path scoped to the resulting URL
     */
    public SplitTeamRehearsalAssignmentsPath rehearsalAssignments() { return new SplitTeamRehearsalAssignmentsPath(RetrofitUtil.appendPath(retrofit, "split_team_rehearsal_assignments/")); }
    /**
     * Navigates to the split team rehearsal assignment path at {@code split_team_rehearsal_assignments/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the split team rehearsal assignment path scoped to the resulting URL
     */
    public SplitTeamRehearsalAssignmentPath rehearsalAssignment(String id) { return new SplitTeamRehearsalAssignmentPath(RetrofitUtil.appendPath(retrofit, "split_team_rehearsal_assignments/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link PlanTimeService} interface for this path
     */
    public PlanTimeService api() { return retrofit.create(PlanTimeService.class); }
}
