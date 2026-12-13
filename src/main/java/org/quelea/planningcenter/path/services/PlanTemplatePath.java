package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanTemplateService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Navigation and service access for a plan template under a service type.
 *
 * <p>Obtain this path from {@link ServiceTypePath#planTemplate(String)}.
 * {@link #items()} accesses template items; {@link #api()} provides operations
 * on the template itself. The selected path determines which resource an
 * eventual request targets.</p>
 */
public class PlanTemplatePath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public PlanTemplatePath(ApiClient client) {
        this.client = client;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link PlanTemplateService} interface for this path
     */
    public PlanTemplateService api() { return client.create(PlanTemplateService.class); }
    /**
     * Navigates to the items path at {@code items/} relative to this path.
     *
     * @return the items path scoped to the resulting URL
     */
    public ItemsPath items() { return new ItemsPath(ApiClientUtil.appendPath(client, "items/")); }
    /**
     * Navigates to the item path at {@code items/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the item path scoped to the resulting URL
     */
    public ItemPath item(String id) { return new ItemPath(ApiClientUtil.appendPath(client, "items/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan person path at {@code team_members/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan person path scoped to the resulting URL
     */
    public PlanPersonPath teamMember(String id) { return new PlanPersonPath(ApiClientUtil.appendPath(client, "team_members/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan notes path at {@code notes/} relative to this path.
     *
     * @return the plan notes path scoped to the resulting URL
     */
    public PlanNotesPath notes() { return new PlanNotesPath(ApiClientUtil.appendPath(client, "notes/")); }
    /**
     * Navigates to the plan note path at {@code notes/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan note path scoped to the resulting URL
     */
    public PlanNotePath note(String id) { return new PlanNotePath(ApiClientUtil.appendPath(client, "notes/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team members path at {@code team_members/} relative to this path.
     *
     * @return the team members path scoped to the resulting URL
     */
    public TeamMembersPath teamMembers() { return new TeamMembersPath(ApiClientUtil.appendPath(client, "team_members/")); }
}
