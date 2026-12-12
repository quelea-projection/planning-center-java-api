package org.quelea.planningcenter.path.services;

import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.KeyService;

/**
 * Navigation and service access for key resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class KeyPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public KeyPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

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
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link KeyService} interface for this path
     */
    public KeyService api() { return retrofit.create(KeyService.class); }
}
