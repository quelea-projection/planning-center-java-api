package org.quelea.planningcenter.path.services;
import org.quelea.planningcenter.service.services.SignupSheetService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
/**
 * Navigation and service access for signup sheet resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class SignupSheetPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public SignupSheetPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the scheduled people path at {@code scheduled_people/} relative to this path.
     *
     * @return the scheduled people path scoped to the resulting URL
     */
    public ScheduledPeoplePath scheduledPeople() { return new ScheduledPeoplePath(RetrofitUtil.appendPath(retrofit, "scheduled_people/")); }
    /**
     * Navigates to the scheduled person path at {@code scheduled_people/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the scheduled person path scoped to the resulting URL
     */
    public ScheduledPersonPath scheduledPerson(String id) { return new ScheduledPersonPath(RetrofitUtil.appendPath(retrofit, "scheduled_people/" + id + "/")); }
    /**
     * Navigates to the signup sheet metadata collection path at {@code signup_sheet_metadata/} relative to this path.
     *
     * @return the signup sheet metadata collection path scoped to the resulting URL
     */
    public SignupSheetMetadataCollectionPath metadata() { return new SignupSheetMetadataCollectionPath(RetrofitUtil.appendPath(retrofit, "signup_sheet_metadata/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link SignupSheetService} interface for this path
     */
    public SignupSheetService api() { return retrofit.create(SignupSheetService.class); }
}
