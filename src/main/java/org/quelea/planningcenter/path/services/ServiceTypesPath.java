package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ServiceTypesService;
import retrofit2.Retrofit;

/**
 * Access to a collection of Services service types.
 *
 * <p>Use {@link OrganizationPath#serviceTypes()} for the organization-level
 * collection, then call {@link #api()} for its operations. The selected
 * parent path determines the scope. To navigate to a known service type, use
 * the relevant parent's service-type-by-ID method.</p>
 */
public class ServiceTypesPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public ServiceTypesPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link ServiceTypesService} interface for this path
     */
    public ServiceTypesService api() {
        return retrofit.create(ServiceTypesService.class);
    }

}
