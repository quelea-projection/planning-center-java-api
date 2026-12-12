package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlansService;
import retrofit2.Retrofit;

/**
 * Access to a collection of plans under a particular parent path.
 *
 * <p>For a service type, obtain this path from {@link ServiceTypePath#plans()}.
 * {@link #api()} exposes collection operations; reads return one page at a
 * time. To address an individual plan, use the parent path's plan-by-ID method.
 * The service type also provides {@link ServiceTypePath#unscopedPlans()} for
 * access to unscoped plans.</p>
 */
public class PlansPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public PlansPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link PlansService} interface for this path
     */
    public PlansService api() {
        return retrofit.create(PlansService.class);
    }
}
