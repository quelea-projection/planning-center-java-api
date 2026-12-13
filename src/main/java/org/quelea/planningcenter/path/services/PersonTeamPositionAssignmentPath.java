package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.PersonTeamPositionAssignmentService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;
/**
 * Navigation and service access for person team position assignment resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class PersonTeamPositionAssignmentPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public PersonTeamPositionAssignmentPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the person path at {@code person/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person(String id) { return new PersonPath(ApiClientUtil.appendPath(client, "person/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team position path at {@code team_position/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the team position path scoped to the resulting URL
     */
    public TeamPositionPath teamPosition(String id) { return new TeamPositionPath(ApiClientUtil.appendPath(client, "team_position/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the person path at {@code person/} relative to this path.
     *
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person() { return new PersonPath(ApiClientUtil.appendPath(client, "person/")); }
    /**
     * Navigates to the team position path at {@code team_position/} relative to this path.
     *
     * @return the team position path scoped to the resulting URL
     */
    public TeamPositionPath teamPosition() { return new TeamPositionPath(ApiClientUtil.appendPath(client, "team_position/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link PersonTeamPositionAssignmentService} interface for this path
     */
    public PersonTeamPositionAssignmentService api() { return client.create(PersonTeamPositionAssignmentService.class); }
}
