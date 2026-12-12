package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.SongsService;
import retrofit2.Retrofit;

/**
 * Access to a song collection in the selected Services scope.
 *
 * <p>For the organization-wide collection, begin at
 * {@link OrganizationPath#songs()} and use {@link #api()} for its operations.
 * To navigate to a song's arrangements or attachments, select the song with
 * {@link OrganizationPath#song(String)}.</p>
 */
public class SongsPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public SongsPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link SongsService} interface for this path
     */
    public SongsService api() {
        return retrofit.create(SongsService.class);
    }

}
