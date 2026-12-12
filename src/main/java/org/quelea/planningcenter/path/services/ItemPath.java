package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ItemService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for item resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class ItemPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public ItemPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Navigates to the item assignments path at {@code item_assignments/} relative to this path.
     *
     * @return the item assignments path scoped to the resulting URL
     */
    public ItemAssignmentsPath itemAssignments() { return new ItemAssignmentsPath(RetrofitUtil.appendPath(retrofit, "item_assignments/")); }
    /**
     * Navigates to the item assignment path at {@code item_assignments/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item assignment path scoped to the resulting URL
     */
    public ItemAssignmentPath itemAssignment(String id) { return new ItemAssignmentPath(RetrofitUtil.appendPath(retrofit, "item_assignments/" + id + "/")); }
    /**
     * Navigates to the item notes path at {@code item_notes/} relative to this path.
     *
     * @return the item notes path scoped to the resulting URL
     */
    public ItemNotesPath itemNotes() { return new ItemNotesPath(RetrofitUtil.appendPath(retrofit, "item_notes/")); }
    /**
     * Navigates to the item note path at {@code item_notes/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item note path scoped to the resulting URL
     */
    public ItemNotePath itemNote(String id) { return new ItemNotePath(RetrofitUtil.appendPath(retrofit, "item_notes/" + id + "/")); }
    /**
     * Navigates to the item times path at {@code item_times/} relative to this path.
     *
     * @return the item times path scoped to the resulting URL
     */
    public ItemTimesPath itemTimes() { return new ItemTimesPath(RetrofitUtil.appendPath(retrofit, "item_times/")); }
    /**
     * Navigates to the item time path at {@code item_times/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath itemTime(String id) { return new ItemTimePath(RetrofitUtil.appendPath(retrofit, "item_times/" + id + "/")); }
    /**
     * Navigates to the song path at {@code song/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the song path scoped to the resulting URL
     */
    public SongPath song(String id) { return new SongPath(RetrofitUtil.appendPath(retrofit, "song/" + id + "/")); }
    /**
     * Navigates to the arrangement path at {@code arrangement/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the arrangement path scoped to the resulting URL
     */
    public ArrangementPath arrangement(String id) { return new ArrangementPath(RetrofitUtil.appendPath(retrofit, "arrangement/" + id + "/")); }
    /**
     * Navigates to the key path at {@code key/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the key path scoped to the resulting URL
     */
    public KeyPath key(String id) { return new KeyPath(RetrofitUtil.appendPath(retrofit, "key/" + id + "/")); }
    /**
     * Navigates to the attachment path at {@code selected_attachment/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath selectedAttachment(String id) { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "selected_attachment/" + id + "/")); }
    /**
     * Navigates to the attachment path at {@code selected_background/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath selectedBackground(String id) { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "selected_background/" + id + "/")); }
    /**
     * Navigates to the song path at {@code song/} relative to this path.
     *
     * @return the song path scoped to the resulting URL
     */
    public SongPath song() { return new SongPath(RetrofitUtil.appendPath(retrofit, "song/")); }
    /**
     * Navigates to the arrangement path at {@code arrangement/} relative to this path.
     *
     * @return the arrangement path scoped to the resulting URL
     */
    public ArrangementPath arrangement() { return new ArrangementPath(RetrofitUtil.appendPath(retrofit, "arrangement/")); }
    /**
     * Navigates to the key path at {@code key/} relative to this path.
     *
     * @return the key path scoped to the resulting URL
     */
    public KeyPath key() { return new KeyPath(RetrofitUtil.appendPath(retrofit, "key/")); }
    /**
     * Navigates to the media path at {@code media/} relative to this path.
     *
     * @return the media path scoped to the resulting URL
     */
    public MediaPath associatedMedia() { return new MediaPath(RetrofitUtil.appendPath(retrofit, "media/")); }
    /**
     * Navigates to the attachment path at {@code selected_attachment/} relative to this path.
     *
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath selectedAttachment() { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "selected_attachment/")); }
    /**
     * Navigates to the attachment path at {@code selected_background/} relative to this path.
     *
     * @return the attachment path scoped to the resulting URL
     */
    public AttachmentPath selectedBackground() { return new AttachmentPath(RetrofitUtil.appendPath(retrofit, "selected_background/")); }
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
     * Navigates to the custom slide path at {@code custom_slides/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the custom slide path scoped to the resulting URL
     */
    public CustomSlidePath customSlide(String id) { return new CustomSlidePath(RetrofitUtil.appendPath(retrofit, "custom_slides/" + id + "/")); }
    /**
     * Navigates to the custom slides path at {@code custom_slides/} relative to this path.
     *
     * @return the custom slides path scoped to the resulting URL
     */
    public CustomSlidesPath customSlides() {
        return new CustomSlidesPath(RetrofitUtil.appendPath(retrofit, "custom_slides/"));
    }

    /**
     * Navigates to the medias path at {@code media/} relative to this path.
     *
     * @return the medias path scoped to the resulting URL
     */
    public MediasPath media() {
        return new MediasPath(RetrofitUtil.appendPath(retrofit, "media/"));
    }

    /**
     * Navigates to the media path at {@code media/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the media path scoped to the resulting URL
     */
    public MediaPath media(String id) {
        return new MediaPath(RetrofitUtil.appendPath(retrofit, "media/" + id + "/"));
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link ItemService} interface for this path
     */
    public ItemService api() {
        return retrofit.create(ItemService.class);
    }
}
