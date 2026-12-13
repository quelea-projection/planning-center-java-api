package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.FolderService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Navigation and service access for folder resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class FolderPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public FolderPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link FolderService} interface for this path
     */
    public FolderService api() { return client.create(FolderService.class); }
    /**
     * Navigates to the folder path at {@code folders/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the folder path scoped to the resulting URL
     */
    public FolderPath folder(String id) { return new FolderPath(ApiClientUtil.appendPath(client, "folders/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the service type path at {@code service_types/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType(String id) { return new ServiceTypePath(ApiClientUtil.appendPath(client, "service_types/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the folders path at {@code folders/} relative to this path.
     *
     * @return the folders path scoped to the resulting URL
     */
    public FoldersPath folders() { return new FoldersPath(ApiClientUtil.appendPath(client, "folders/")); }
    /**
     * Navigates to the service types path at {@code service_types/} relative to this path.
     *
     * @return the service types path scoped to the resulting URL
     */
    public ServiceTypesPath serviceTypes() { return new ServiceTypesPath(ApiClientUtil.appendPath(client, "service_types/")); }
}
