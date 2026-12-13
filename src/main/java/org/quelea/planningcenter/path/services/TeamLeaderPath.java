package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.TeamLeaderService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Navigation and service access for team leader resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class TeamLeaderPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public TeamLeaderPath(ApiClient client) {
        this.client = client;
    }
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
     * Navigates to the team path at {@code team/} relative to this path.
     *
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team() { return new TeamPath(ApiClientUtil.appendPath(client, "team/")); }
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
     * @return the {@link TeamLeaderService} interface for this path
     */
    public TeamLeaderService api() { return client.create(TeamLeaderService.class); }
}
