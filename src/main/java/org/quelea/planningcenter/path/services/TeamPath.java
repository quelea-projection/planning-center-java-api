package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.service.services.TeamService;
/**
 * Navigation and service access for team resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class TeamPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public TeamPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the team positions path at {@code team_positions/} relative to this path.
     *
     * @return the team positions path scoped to the resulting URL
     */
    public TeamPositionsPath positions() { return new TeamPositionsPath(ApiClientUtil.appendPath(client, "team_positions/")); }
    /**
     * Navigates to the person team position assignments path at {@code person_team_position_assignments/} relative to this path.
     *
     * @return the person team position assignments path scoped to the resulting URL
     */
    public PersonTeamPositionAssignmentsPath positionAssignments() { return new PersonTeamPositionAssignmentsPath(ApiClientUtil.appendPath(client, "person_team_position_assignments/")); }
    /**
     * Navigates to the person team position assignment path at {@code person_team_position_assignments/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the person team position assignment path scoped to the resulting URL
     */
    public PersonTeamPositionAssignmentPath positionAssignment(String id) { return new PersonTeamPositionAssignmentPath(ApiClientUtil.appendPath(client, "person_team_position_assignments/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team leaders path at {@code team_leaders/} relative to this path.
     *
     * @return the team leaders path scoped to the resulting URL
     */
    public TeamLeadersPath teamLeaders() { return new TeamLeadersPath(ApiClientUtil.appendPath(client, "team_leaders/")); }
    /**
     * Navigates to the team leader path at {@code team_leaders/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the team leader path scoped to the resulting URL
     */
    public TeamLeaderPath teamLeader(String id) { return new TeamLeaderPath(ApiClientUtil.appendPath(client, "team_leaders/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the people path at {@code people/} relative to this path.
     *
     * @return the people path scoped to the resulting URL
     */
    public PeoplePath people() { return new PeoplePath(ApiClientUtil.appendPath(client, "people/")); }
    /**
     * Navigates to the person path at {@code people/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person(String id) { return new PersonPath(ApiClientUtil.appendPath(client, "people/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the service types path at {@code service_types/} relative to this path.
     *
     * @return the service types path scoped to the resulting URL
     */
    public ServiceTypesPath serviceTypes() { return new ServiceTypesPath(ApiClientUtil.appendPath(client, "service_types/")); }
    /**
     * Navigates to the service type path at {@code service_types/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType(String id) { return new ServiceTypePath(ApiClientUtil.appendPath(client, "service_types/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link TeamService} interface for this path
     */
    public TeamService api() { return client.create(TeamService.class); }
}
