package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.SplitTeamRehearsalAssignmentService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for split team rehearsal assignment resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class SplitTeamRehearsalAssignmentPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public SplitTeamRehearsalAssignmentPath(Retrofit retrofit) {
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
     * Navigates to the team path at {@code team/} relative to this path.
     *
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link SplitTeamRehearsalAssignmentService} interface for this path
     */
    public SplitTeamRehearsalAssignmentService api() { return retrofit.create(SplitTeamRehearsalAssignmentService.class); }
}
