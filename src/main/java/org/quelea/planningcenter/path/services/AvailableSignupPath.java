package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.AvailableSignupService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;
/**
 * Navigation and service access for available signup resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class AvailableSignupPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public AvailableSignupPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the signup sheets path at {@code signup_sheets/} relative to this path.
     *
     * @return the signup sheets path scoped to the resulting URL
     */
    public SignupSheetsPath signupSheets() { return new SignupSheetsPath(ApiClientUtil.appendPath(client, "signup_sheets/")); }
    /**
     * Navigates to the signup sheet path at {@code signup_sheets/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the signup sheet path scoped to the resulting URL
     */
    public SignupSheetPath signupSheet(String id) { return new SignupSheetPath(ApiClientUtil.appendPath(client, "signup_sheets/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link AvailableSignupService} interface for this path
     */
    public AvailableSignupService api() { return client.create(AvailableSignupService.class); }
}
