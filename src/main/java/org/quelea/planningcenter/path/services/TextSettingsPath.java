package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.TextSettingsService;
import org.quelea.planningcenter.http.ApiClient;
/**
 * Navigation and service access for text settings resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class TextSettingsPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public TextSettingsPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link TextSettingsService} interface for this path
     */
    public TextSettingsService api() { return client.create(TextSettingsService.class); }
}
