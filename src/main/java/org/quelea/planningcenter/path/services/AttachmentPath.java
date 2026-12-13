package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.AttachmentService;
import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.util.ApiClientUtil;

/**
 * Navigation and service access for attachment resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class AttachmentPath {

    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public AttachmentPath(ApiClient client) {
        this.client = client;
    }

    /**
     * Navigates to the zooms path at {@code zooms/} relative to this path.
     *
     * <p>Zoom operations are documented for media attachments.
     *
     * @return the zooms path scoped to the resulting URL
     */
    public ZoomsPath zooms() { return new ZoomsPath(ApiClientUtil.appendPath(client, "zooms/")); }
    /**
     * Navigates to the zoom path at {@code zooms/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the zoom path scoped to the resulting URL
     */
    public ZoomPath zoom(String id) { return new ZoomPath(ApiClientUtil.appendPath(client, "zooms/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link AttachmentService} interface for this path
     */
    public AttachmentService api() {
        return client.create(AttachmentService.class);
    }
}
