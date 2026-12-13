package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.service.services.ArrangementService;

/**
 * Navigation and service access for arrangement resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class ArrangementPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public ArrangementPath(ApiClient client) {
        this.client = client;
    }

    /**
     * Navigates to the arrangement sections path at {@code sections/} relative to this path.
     *
     * @return the arrangement sections path scoped to the resulting URL
     */
    public ArrangementSectionsPath sections() { return new ArrangementSectionsPath(ApiClientUtil.appendPath(client, "sections/")); }
    /**
     * Navigates to the keys path at {@code keys/} relative to this path.
     *
     * @return the keys path scoped to the resulting URL
     */
    public KeysPath keys() { return new KeysPath(ApiClientUtil.appendPath(client, "keys/")); }
    /**
     * Navigates to the key path at {@code keys/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the key path scoped to the resulting URL
     */
    public KeyPath key(String id) { return new KeyPath(ApiClientUtil.appendPath(client, "keys/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the attachments path at {@code attachments/} relative to this path.
     *
     * @return the attachments path scoped to the resulting URL
     */
    public AttachmentsPath attachments() { return new AttachmentsPath(ApiClientUtil.appendPath(client, "attachments/")); }
    /**
     * Navigates to the attachment path at {@code attachments/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath attachment(String id) { return new AttachmentPath(ApiClientUtil.appendPath(client, "attachments/" + ApiClientUtil.pathSegment(id) + "/")); }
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
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link ArrangementService} interface for this path
     */
    public ArrangementService api() { return client.create(ArrangementService.class); }
}
