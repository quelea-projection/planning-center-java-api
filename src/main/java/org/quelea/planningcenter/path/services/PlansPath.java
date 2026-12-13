package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlansService;
import org.quelea.planningcenter.http.ApiClient;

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

    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public PlansPath(ApiClient client) {
        this.client = client;
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link PlansService} interface for this path
     */
    public PlansService api() {
        return client.create(PlansService.class);
    }
}
