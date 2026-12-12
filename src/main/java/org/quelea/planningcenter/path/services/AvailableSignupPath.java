package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.AvailableSignupService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
/**
 * Navigation and service access for available signup resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class AvailableSignupPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public AvailableSignupPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the signup sheets path at {@code signup_sheets/} relative to this path.
     *
     * @return the signup sheets path scoped to the resulting URL
     */
    public SignupSheetsPath signupSheets() { return new SignupSheetsPath(RetrofitUtil.appendPath(retrofit, "signup_sheets/")); }
    /**
     * Navigates to the signup sheet path at {@code signup_sheets/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the signup sheet path scoped to the resulting URL
     */
    public SignupSheetPath signupSheet(String id) { return new SignupSheetPath(RetrofitUtil.appendPath(retrofit, "signup_sheets/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link AvailableSignupService} interface for this path
     */
    public AvailableSignupService api() { return retrofit.create(AvailableSignupService.class); }
}
