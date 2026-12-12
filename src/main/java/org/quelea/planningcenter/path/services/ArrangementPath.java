package org.quelea.planningcenter.path.services;

import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.ArrangementService;

/**
 * Navigation and service access for arrangement resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class ArrangementPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public ArrangementPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Navigates to the arrangement sections path at {@code sections/} relative to this path.
     *
     * @return the arrangement sections path scoped to the resulting URL
     */
    public ArrangementSectionsPath sections() { return new ArrangementSectionsPath(RetrofitUtil.appendPath(retrofit, "sections/")); }
    /**
     * Navigates to the keys path at {@code keys/} relative to this path.
     *
     * @return the keys path scoped to the resulting URL
     */
    public KeysPath keys() { return new KeysPath(RetrofitUtil.appendPath(retrofit, "keys/")); }
    /**
     * Navigates to the key path at {@code keys/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the key path scoped to the resulting URL
     */
    public KeyPath key(String id) { return new KeyPath(RetrofitUtil.appendPath(retrofit, "keys/" + id + "/")); }
    /**
     * Navigates to the attachments path at {@code attachments/} relative to this path.
     *
     * @return the attachments path scoped to the resulting URL
     */
    public AttachmentsPath attachments() { return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/")); }
    /**
     * Navigates to the attachment path at {@code attachments/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath attachment(String id) { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/")); }
    /**
     * Navigates to the tag path at {@code tags/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the tag path scoped to the resulting URL
     */
    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
    /**
     * Navigates to the tags path at {@code tags/} relative to this path.
     *
     * @return the tags path scoped to the resulting URL
     */
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link ArrangementService} interface for this path
     */
    public ArrangementService api() { return retrofit.create(ArrangementService.class); }
}
