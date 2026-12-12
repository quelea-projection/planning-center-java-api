package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ItemNoteService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for item note resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class ItemNotePath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public ItemNotePath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the item note category path at {@code item_note_category/{id}/} relative to this path.
     *
     * <p>The category association is documented under the last scheduled item route.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item note category path scoped to the resulting URL
     */
    public ItemNoteCategoryPath category(String id) { return new ItemNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "item_note_category/" + id + "/")); }
    /**
     * Navigates to the item note category path at {@code item_note_category/} relative to this path.
     *
     * @return the item note category path scoped to the resulting URL
     */
    public ItemNoteCategoryPath category() { return new ItemNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "item_note_category/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link ItemNoteService} interface for this path
     */
    public ItemNoteService api() { return retrofit.create(ItemNoteService.class); }
}
