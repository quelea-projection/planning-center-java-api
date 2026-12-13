package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.TagGroupService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Navigation and service access for tag group resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class TagGroupPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public TagGroupPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the tag path at {@code tags/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the tag path scoped to the resulting URL
     */
    public TagPath tag(String id) { return new TagPath(ApiClientUtil.appendPath(client, "tags/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the tags path at {@code tags/} relative to this path.
     *
     * @return the tags path scoped to the resulting URL
     */
    public TagsPath tags() { return new TagsPath(ApiClientUtil.appendPath(client, "tags/")); }
    /**
     * Navigates to the folder path at {@code folder/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the folder path scoped to the resulting URL
     */
    public FolderPath folder(String id) { return new FolderPath(ApiClientUtil.appendPath(client, "folder/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the folder path at {@code folder/} relative to this path.
     *
     * @return the folder path scoped to the resulting URL
     */
    public FolderPath folder() { return new FolderPath(ApiClientUtil.appendPath(client, "folder/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link TagGroupService} interface for this path
     */
    public TagGroupService api() { return client.create(TagGroupService.class); }
}
