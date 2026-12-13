package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.util.ApiClientUtil;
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
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public SongPath(ApiClient client) {
        this.client = client;
    }

    /**
     * Navigates to the song schedules path at {@code song_schedules/} relative to this path.
     *
     * @return the song schedules path scoped to the resulting URL
     */
    public SongSchedulesPath schedules() { return new SongSchedulesPath(ApiClientUtil.appendPath(client, "song_schedules/")); }
    /**
     * Navigates to the song schedule path at {@code song_schedules/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the song schedule path scoped to the resulting URL
     */
    public SongSchedulePath schedule(String id) { return new SongSchedulePath(ApiClientUtil.appendPath(client, "song_schedules/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the arrangements path at {@code unscoped_arrangements/} relative to this path.
     *
     * <p>Includes archived arrangements so they can be found for restoration.
     * The published references disagree about the restore route; see
     * {@link org.quelea.planningcenter.service.services.ArrangementService#unarchive()}.</p>
     *
     * @return the arrangements path scoped to the resulting URL
     */
    public ArrangementsPath unscopedArrangements() { return new ArrangementsPath(ApiClientUtil.appendPath(client, "unscoped_arrangements/")); }
    /**
     * Navigates to the arrangement path at {@code unscoped_arrangements/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the arrangement path scoped to the resulting URL
     */
    public ArrangementPath unscopedArrangement(String id) { return new ArrangementPath(ApiClientUtil.appendPath(client, "unscoped_arrangements/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the arrangements path at {@code arrangements/} relative to this path.
     *
     * @return the arrangements path scoped to the resulting URL
     */
    public ArrangementsPath arrangements() { return new ArrangementsPath(ApiClientUtil.appendPath(client, "arrangements/")); }
    /**
     * Navigates to the arrangement path at {@code arrangements/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the arrangement path scoped to the resulting URL
     */
    public ArrangementPath arrangement(String id) { return new ArrangementPath(ApiClientUtil.appendPath(client, "arrangements/" + ApiClientUtil.pathSegment(id) + "/")); }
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
     * Navigates to the item path at {@code last_scheduled_item/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the item path scoped to the resulting URL
     */
    public ItemPath lastScheduledItem(String id) { return new ItemPath(ApiClientUtil.appendPath(client, "last_scheduled_item/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link SongService} interface for this path
     */
    public SongService api() { return client.create(SongService.class); }
}
