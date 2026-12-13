package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ServiceTypesService;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Access to a collection of Services service types.
 *
 * <p>Use {@link OrganizationPath#serviceTypes()} for the organization-level
 * collection, then call {@link #api()} for its operations. The selected
 * parent path determines the scope. To navigate to a known service type, use
 * the relevant parent's service-type-by-ID method.</p>
 */
public class ServiceTypesPath {

    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public ServiceTypesPath(ApiClient client) {
        this.client = client;
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link ServiceTypesService} interface for this path
     */
    public ServiceTypesService api() {
        return client.create(ServiceTypesService.class);
    }

}
