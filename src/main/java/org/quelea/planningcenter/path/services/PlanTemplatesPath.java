package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.PlanTemplatesService;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Access to the plan templates under a service type.
 *
 * <p>Start with {@link ServiceTypePath#planTemplates()} and use {@link #api()}
 * for collection operations. To address one template and navigate its related
 * resources, use {@link ServiceTypePath#planTemplate(String)}.</p>
 */
public class PlanTemplatesPath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public PlanTemplatesPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link PlanTemplatesService} interface for this path
     */
    public PlanTemplatesService api() { return client.create(PlanTemplatesService.class); }
}
