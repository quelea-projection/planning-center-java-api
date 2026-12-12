package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.MediaService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for media resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class MediaPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public MediaPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Navigates to the media schedules path at {@code media_schedules/} relative to this path.
     *
     * @return the media schedules path scoped to the resulting URL
     */
    public MediaSchedulesPath schedules() { return new MediaSchedulesPath(RetrofitUtil.appendPath(retrofit, "media_schedules/")); }
    /**
     * Navigates to the media schedule path at {@code media_schedules/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the media schedule path scoped to the resulting URL
     */
    public MediaSchedulePath schedule(String id) { return new MediaSchedulePath(RetrofitUtil.appendPath(retrofit, "media_schedules/" + id + "/")); }

    /**
     * Navigates to the attachments path at {@code attachments/} relative to this path.
     *
     * @return the attachments path scoped to the resulting URL
     */
    public AttachmentsPath attachments() {
        return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/"));
    }

    /**
     * Navigates to the attachment path at {@code attachments/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath attachment(String id) {
        return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "attachments/" + id + "/"));
    }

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
     * @return the {@link MediaService} interface for this path
     */
    public MediaService api() {
        return retrofit.create(MediaService.class);
    }
}
