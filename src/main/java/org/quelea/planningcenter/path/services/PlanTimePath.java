package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanTimeService;
import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.util.ApiClientUtil;

/**
 * Navigation and service access for plan time resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class PlanTimePath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public PlanTimePath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the split team rehearsal assignments path at {@code split_team_rehearsal_assignments/} relative to this path.
     *
     * @return the split team rehearsal assignments path scoped to the resulting URL
     */
    public SplitTeamRehearsalAssignmentsPath rehearsalAssignments() { return new SplitTeamRehearsalAssignmentsPath(ApiClientUtil.appendPath(client, "split_team_rehearsal_assignments/")); }
    /**
     * Navigates to the split team rehearsal assignment path at {@code split_team_rehearsal_assignments/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the split team rehearsal assignment path scoped to the resulting URL
     */
    public SplitTeamRehearsalAssignmentPath rehearsalAssignment(String id) { return new SplitTeamRehearsalAssignmentPath(ApiClientUtil.appendPath(client, "split_team_rehearsal_assignments/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link PlanTimeService} interface for this path
     */
    public PlanTimeService api() { return client.create(PlanTimeService.class); }
}
