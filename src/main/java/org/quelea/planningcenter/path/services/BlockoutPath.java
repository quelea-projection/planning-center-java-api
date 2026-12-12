package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.BlockoutService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
/**
 * Navigation and service access for blockout resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class BlockoutPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public BlockoutPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the blockout dates path at {@code blockout_dates/} relative to this path.
     *
     * @return the blockout dates path scoped to the resulting URL
     */
    public BlockoutDatesPath dates() { return new BlockoutDatesPath(RetrofitUtil.appendPath(retrofit, "blockout_dates/")); }
    /**
     * Navigates to the blockout date path at {@code blockout_dates/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the blockout date path scoped to the resulting URL
     */
    public BlockoutDatePath date(String id) { return new BlockoutDatePath(RetrofitUtil.appendPath(retrofit, "blockout_dates/" + id + "/")); }
    /**
     * Navigates to the blockout exceptions path at {@code blockout_exceptions/} relative to this path.
     *
     * @return the blockout exceptions path scoped to the resulting URL
     */
    public BlockoutExceptionsPath exceptions() { return new BlockoutExceptionsPath(RetrofitUtil.appendPath(retrofit, "blockout_exceptions/")); }
    /**
     * Navigates to the blockout exception path at {@code blockout_exceptions/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the blockout exception path scoped to the resulting URL
     */
    public BlockoutExceptionPath exception(String id) { return new BlockoutExceptionPath(RetrofitUtil.appendPath(retrofit, "blockout_exceptions/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link BlockoutService} interface for this path
     */
    public BlockoutService api() { return retrofit.create(BlockoutService.class); }
}
