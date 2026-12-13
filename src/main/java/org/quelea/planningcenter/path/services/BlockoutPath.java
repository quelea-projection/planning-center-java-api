package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.BlockoutService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;
/**
 * Navigation and service access for blockout resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class BlockoutPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public BlockoutPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the blockout dates path at {@code blockout_dates/} relative to this path.
     *
     * @return the blockout dates path scoped to the resulting URL
     */
    public BlockoutDatesPath dates() { return new BlockoutDatesPath(ApiClientUtil.appendPath(client, "blockout_dates/")); }
    /**
     * Navigates to the blockout date path at {@code blockout_dates/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the blockout date path scoped to the resulting URL
     */
    public BlockoutDatePath date(String id) { return new BlockoutDatePath(ApiClientUtil.appendPath(client, "blockout_dates/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the blockout exceptions path at {@code blockout_exceptions/} relative to this path.
     *
     * @return the blockout exceptions path scoped to the resulting URL
     */
    public BlockoutExceptionsPath exceptions() { return new BlockoutExceptionsPath(ApiClientUtil.appendPath(client, "blockout_exceptions/")); }
    /**
     * Navigates to the blockout exception path at {@code blockout_exceptions/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the blockout exception path scoped to the resulting URL
     */
    public BlockoutExceptionPath exception(String id) { return new BlockoutExceptionPath(ApiClientUtil.appendPath(client, "blockout_exceptions/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link BlockoutService} interface for this path
     */
    public BlockoutService api() { return client.create(BlockoutService.class); }
}
