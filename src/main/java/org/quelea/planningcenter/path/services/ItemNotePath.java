package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ItemNoteService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Navigation and service access for item note resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class ItemNotePath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public ItemNotePath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the item note category path at {@code item_note_category/{id}/} relative to this path.
     *
     * <p>The category association is documented under the last scheduled item route.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the item note category path scoped to the resulting URL
     */
    public ItemNoteCategoryPath category(String id) { return new ItemNoteCategoryPath(ApiClientUtil.appendPath(client, "item_note_category/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the item note category path at {@code item_note_category/} relative to this path.
     *
     * @return the item note category path scoped to the resulting URL
     */
    public ItemNoteCategoryPath category() { return new ItemNoteCategoryPath(ApiClientUtil.appendPath(client, "item_note_category/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link ItemNoteService} interface for this path
     */
    public ItemNoteService api() { return client.create(ItemNoteService.class); }
}
