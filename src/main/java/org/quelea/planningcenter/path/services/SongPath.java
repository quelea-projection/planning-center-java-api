package org.quelea.planningcenter.path.services;

import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.SongService;

/**
 * Navigation and service access for one Services song.
 *
 * <p>Obtain this path from {@link OrganizationPath#song(String)}. Use
 * {@link #arrangements()} or {@link #arrangement(String)} for arrangements,
 * and {@link #attachments()} for files associated with the song. The
 * unscoped arrangement paths are useful when working with archived
 * arrangements. Navigation itself does not contact the server.</p>
 */
public class SongPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public SongPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Navigates to the song schedules path at {@code song_schedules/} relative to this path.
     *
     * @return the song schedules path scoped to the resulting URL
     */
    public SongSchedulesPath schedules() { return new SongSchedulesPath(RetrofitUtil.appendPath(retrofit, "song_schedules/")); }
    /**
     * Navigates to the song schedule path at {@code song_schedules/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the song schedule path scoped to the resulting URL
     */
    public SongSchedulePath schedule(String id) { return new SongSchedulePath(RetrofitUtil.appendPath(retrofit, "song_schedules/" + id + "/")); }
    /**
     * Navigates to the arrangements path at {@code unscoped_arrangements/} relative to this path.
     *
     * <p>Includes archived arrangements so they can be found for restoration.
     * The published references disagree about the restore route; see
     * {@link org.quelea.planningcenter.service.services.ArrangementService#unarchive()}.</p>
     *
     * @return the arrangements path scoped to the resulting URL
     */
    public ArrangementsPath unscopedArrangements() { return new ArrangementsPath(RetrofitUtil.appendPath(retrofit, "unscoped_arrangements/")); }
    /**
     * Navigates to the arrangement path at {@code unscoped_arrangements/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the arrangement path scoped to the resulting URL
     */
    public ArrangementPath unscopedArrangement(String id) { return new ArrangementPath(RetrofitUtil.appendPath(retrofit, "unscoped_arrangements/" + id + "/")); }
    /**
     * Navigates to the arrangements path at {@code arrangements/} relative to this path.
     *
     * @return the arrangements path scoped to the resulting URL
     */
    public ArrangementsPath arrangements() { return new ArrangementsPath(RetrofitUtil.appendPath(retrofit, "arrangements/")); }
    /**
     * Navigates to the arrangement path at {@code arrangements/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the arrangement path scoped to the resulting URL
     */
    public ArrangementPath arrangement(String id) { return new ArrangementPath(RetrofitUtil.appendPath(retrofit, "arrangements/" + id + "/")); }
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
     * Navigates to the item path at {@code last_scheduled_item/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item path scoped to the resulting URL
     */
    public ItemPath lastScheduledItem(String id) { return new ItemPath(RetrofitUtil.appendPath(retrofit, "last_scheduled_item/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link SongService} interface for this path
     */
    public SongService api() { return retrofit.create(SongService.class); }
}
