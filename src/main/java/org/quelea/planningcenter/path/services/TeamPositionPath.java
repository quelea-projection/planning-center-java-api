package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.TeamPositionService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;
/**
 * Navigation and service access for team position resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class TeamPositionPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public TeamPositionPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the tags path at {@code tags/} relative to this path.
     *
     * @return the tags path scoped to the resulting URL
     */
    public TagsPath tags() { return new TagsPath(ApiClientUtil.appendPath(client, "tags/")); }
    /**
     * Navigates to the tag path at {@code tags/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the tag path scoped to the resulting URL
     */
    public TagPath tag(String id) { return new TagPath(ApiClientUtil.appendPath(client, "tags/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team path at {@code team/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team(String id) { return new TeamPath(ApiClientUtil.appendPath(client, "team/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team path at {@code team/} relative to this path.
     *
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team() { return new TeamPath(ApiClientUtil.appendPath(client, "team/")); }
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
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link TeamPositionService} interface for this path
     */
    public TeamPositionService api() { return client.create(TeamPositionService.class); }
}
