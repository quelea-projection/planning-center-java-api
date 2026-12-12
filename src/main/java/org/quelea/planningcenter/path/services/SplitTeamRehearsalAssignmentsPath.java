package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.SplitTeamRehearsalAssignmentsService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for split team rehearsal assignments resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class SplitTeamRehearsalAssignmentsPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public SplitTeamRehearsalAssignmentsPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link SplitTeamRehearsalAssignmentsService} interface for this path
     */
    public SplitTeamRehearsalAssignmentsService api() { return retrofit.create(SplitTeamRehearsalAssignmentsService.class); }
}
