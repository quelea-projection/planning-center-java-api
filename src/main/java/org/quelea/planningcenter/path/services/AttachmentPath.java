package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.AttachmentService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;

/**
 * Navigation and service access for attachment resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class AttachmentPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public AttachmentPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Navigates to the zooms path at {@code zooms/} relative to this path.
     *
     * <p>Zoom operations are documented for media attachments.
     *
     * @return the zooms path scoped to the resulting URL
     */
    public ZoomsPath zooms() { return new ZoomsPath(RetrofitUtil.appendPath(retrofit, "zooms/")); }
    /**
     * Navigates to the zoom path at {@code zooms/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the zoom path scoped to the resulting URL
     */
    public ZoomPath zoom(String id) { return new ZoomPath(RetrofitUtil.appendPath(retrofit, "zooms/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link AttachmentService} interface for this path
     */
    public AttachmentService api() {
        return retrofit.create(AttachmentService.class);
    }
}
