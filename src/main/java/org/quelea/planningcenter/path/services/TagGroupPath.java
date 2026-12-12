package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.TagGroupService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for tag group resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class TagGroupPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public TagGroupPath(Retrofit retrofit) {
        this.retrofit = retrofit;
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
     * Navigates to the folder path at {@code folder/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the folder path scoped to the resulting URL
     */
    public FolderPath folder(String id) { return new FolderPath(RetrofitUtil.appendPath(retrofit, "folder/" + id + "/")); }
    /**
     * Navigates to the folder path at {@code folder/} relative to this path.
     *
     * @return the folder path scoped to the resulting URL
     */
    public FolderPath folder() { return new FolderPath(RetrofitUtil.appendPath(retrofit, "folder/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link TagGroupService} interface for this path
     */
    public TagGroupService api() { return retrofit.create(TagGroupService.class); }
}
