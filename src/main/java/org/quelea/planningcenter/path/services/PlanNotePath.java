package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanNoteService;
import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.util.ApiClientUtil;

/**
 * Navigation and service access for plan note resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class PlanNotePath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public PlanNotePath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the plan note category path at {@code plan_note_category/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan note category path scoped to the resulting URL
     */
    public PlanNoteCategoryPath category(String id) { return new PlanNoteCategoryPath(ApiClientUtil.appendPath(client, "plan_note_category/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan note category path at {@code plan_note_category/} relative to this path.
     *
     * @return the plan note category path scoped to the resulting URL
     */
    public PlanNoteCategoryPath category() {
        return new PlanNoteCategoryPath(ApiClientUtil.appendPath(client, "plan_note_category/"));
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link PlanNoteService} interface for this path
     */
    public PlanNoteService api() { return client.create(PlanNoteService.class); }
}
