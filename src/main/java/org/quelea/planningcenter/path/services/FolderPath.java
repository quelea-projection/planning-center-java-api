package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.FolderService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for folder resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class FolderPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public FolderPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link FolderService} interface for this path
     */
    public FolderService api() { return retrofit.create(FolderService.class); }
    /**
     * Navigates to the folder path at {@code folders/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the folder path scoped to the resulting URL
     */
    public FolderPath folder(String id) { return new FolderPath(RetrofitUtil.appendPath(retrofit, "folders/" + id + "/")); }
    /**
     * Navigates to the service type path at {@code service_types/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType(String id) { return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_types/" + id + "/")); }
    /**
     * Navigates to the folders path at {@code folders/} relative to this path.
     *
     * @return the folders path scoped to the resulting URL
     */
    public FoldersPath folders() { return new FoldersPath(RetrofitUtil.appendPath(retrofit, "folders/")); }
    /**
     * Navigates to the service types path at {@code service_types/} relative to this path.
     *
     * @return the service types path scoped to the resulting URL
     */
    public ServiceTypesPath serviceTypes() { return new ServiceTypesPath(RetrofitUtil.appendPath(retrofit, "service_types/")); }
}
