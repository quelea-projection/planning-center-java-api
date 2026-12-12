package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanTemplateService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for a plan template under a service type.
 *
 * <p>Obtain this path from {@link ServiceTypePath#planTemplate(String)}.
 * {@link #items()} accesses template items; {@link #api()} provides operations
 * on the template itself. The selected path determines which resource an
 * eventual request targets.</p>
 */
public class PlanTemplatePath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public PlanTemplatePath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link PlanTemplateService} interface for this path
     */
    public PlanTemplateService api() { return retrofit.create(PlanTemplateService.class); }
    /**
     * Navigates to the items path at {@code items/} relative to this path.
     *
     * @return the items path scoped to the resulting URL
     */
    public ItemsPath items() { return new ItemsPath(RetrofitUtil.appendPath(retrofit, "items/")); }
    /**
     * Navigates to the item path at {@code items/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item path scoped to the resulting URL
     */
    public ItemPath item(String id) { return new ItemPath(RetrofitUtil.appendPath(retrofit, "items/" + id + "/")); }
    /**
     * Navigates to the plan person path at {@code team_members/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan person path scoped to the resulting URL
     */
    public PlanPersonPath teamMember(String id) { return new PlanPersonPath(RetrofitUtil.appendPath(retrofit, "team_members/" + id + "/")); }
    /**
     * Navigates to the plan notes path at {@code notes/} relative to this path.
     *
     * @return the plan notes path scoped to the resulting URL
     */
    public PlanNotesPath notes() { return new PlanNotesPath(RetrofitUtil.appendPath(retrofit, "notes/")); }
    /**
     * Navigates to the plan note path at {@code notes/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan note path scoped to the resulting URL
     */
    public PlanNotePath note(String id) { return new PlanNotePath(RetrofitUtil.appendPath(retrofit, "notes/" + id + "/")); }
    /**
     * Navigates to the team members path at {@code team_members/} relative to this path.
     *
     * @return the team members path scoped to the resulting URL
     */
    public TeamMembersPath teamMembers() { return new TeamMembersPath(RetrofitUtil.appendPath(retrofit, "team_members/")); }
}
