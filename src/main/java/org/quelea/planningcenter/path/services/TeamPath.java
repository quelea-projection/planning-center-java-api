package org.quelea.planningcenter.path.services;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.TeamService;
/**
 * Navigation and service access for team resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class TeamPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public TeamPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the team positions path at {@code team_positions/} relative to this path.
     *
     * @return the team positions path scoped to the resulting URL
     */
    public TeamPositionsPath positions() { return new TeamPositionsPath(RetrofitUtil.appendPath(retrofit, "team_positions/")); }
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
     * Navigates to the team leaders path at {@code team_leaders/} relative to this path.
     *
     * @return the team leaders path scoped to the resulting URL
     */
    public TeamLeadersPath teamLeaders() { return new TeamLeadersPath(RetrofitUtil.appendPath(retrofit, "team_leaders/")); }
    /**
     * Navigates to the team leader path at {@code team_leaders/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the team leader path scoped to the resulting URL
     */
    public TeamLeaderPath teamLeader(String id) { return new TeamLeaderPath(RetrofitUtil.appendPath(retrofit, "team_leaders/" + id + "/")); }
    /**
     * Navigates to the people path at {@code people/} relative to this path.
     *
     * @return the people path scoped to the resulting URL
     */
    public PeoplePath people() { return new PeoplePath(RetrofitUtil.appendPath(retrofit, "people/")); }
    /**
     * Navigates to the person path at {@code people/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "people/" + id + "/")); }
    /**
     * Navigates to the service types path at {@code service_types/} relative to this path.
     *
     * @return the service types path scoped to the resulting URL
     */
    public ServiceTypesPath serviceTypes() { return new ServiceTypesPath(RetrofitUtil.appendPath(retrofit, "service_types/")); }
    /**
     * Navigates to the service type path at {@code service_types/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType(String id) { return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_types/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link TeamService} interface for this path
     */
    public TeamService api() { return retrofit.create(TeamService.class); }
}
