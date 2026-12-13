package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.service.services.ArrangementsService;

/**
 * Access to an arrangement collection under a song.
 *
 * <p>{@link SongPath#arrangements()} selects the ordinary collection;
 * {@link SongPath#unscopedArrangements()} selects the unscoped collection,
 * which includes archived arrangements. The service returned by {@link #api()}
 * uses whichever parent path was selected.</p>
 */
public class ArrangementsPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public ArrangementsPath(ApiClient client) {
        this.client = client;
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link ArrangementsService} interface for this path
     */
    public ArrangementsService api() { return client.create(ArrangementsService.class); }
}
