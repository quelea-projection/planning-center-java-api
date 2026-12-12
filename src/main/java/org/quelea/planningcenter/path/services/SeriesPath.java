package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.SeriesService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
/**
 * Navigation and service access for series resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class SeriesPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public SeriesPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the plans path at {@code plans/} relative to this path.
     *
     * @return the plans path scoped to the resulting URL
     */
    public PlansPath plans() { return new PlansPath(RetrofitUtil.appendPath(retrofit, "plans/")); }
    /**
     * Navigates to the plan path at {@code plans/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath plan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "plans/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link SeriesService} interface for this path
     */
    public SeriesService api() { return retrofit.create(SeriesService.class); }
}
