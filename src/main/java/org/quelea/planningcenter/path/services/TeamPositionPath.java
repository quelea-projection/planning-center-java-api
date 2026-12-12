package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.TeamPositionService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
/**
 * Navigation and service access for team position resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class TeamPositionPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public TeamPositionPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the tags path at {@code tags/} relative to this path.
     *
     * @return the tags path scoped to the resulting URL
     */
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    /**
     * Navigates to the tag path at {@code tags/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the tag path scoped to the resulting URL
     */
    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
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
     * Navigates to the person team position assignments path at {@code person_team_position_assignments/} relative to this path.
     *
     * @return the person team position assignments path scoped to the resulting URL
     */
    public PersonTeamPositionAssignmentsPath positionAssignments() { return new PersonTeamPositionAssignmentsPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/")); }
    /**
     * Navigates to the person team position assignment path at {@code person_team_position_assignments/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the person team position assignment path scoped to the resulting URL
     */
    public PersonTeamPositionAssignmentPath positionAssignment(String id) { return new PersonTeamPositionAssignmentPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link TeamPositionService} interface for this path
     */
    public TeamPositionService api() { return retrofit.create(TeamPositionService.class); }
}
