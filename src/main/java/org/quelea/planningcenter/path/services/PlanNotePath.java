package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanNoteService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;

/**
 * Navigation and service access for plan note resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class PlanNotePath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public PlanNotePath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the plan note category path at {@code plan_note_category/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan note category path scoped to the resulting URL
     */
    public PlanNoteCategoryPath category(String id) { return new PlanNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "plan_note_category/" + id + "/")); }
    /**
     * Navigates to the plan note category path at {@code plan_note_category/} relative to this path.
     *
     * @return the plan note category path scoped to the resulting URL
     */
    public PlanNoteCategoryPath category() {
        return new PlanNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "plan_note_category/"));
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link PlanNoteService} interface for this path
     */
    public PlanNoteService api() { return retrofit.create(PlanNoteService.class); }
}
