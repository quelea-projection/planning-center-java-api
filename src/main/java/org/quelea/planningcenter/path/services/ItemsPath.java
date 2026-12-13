package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ItemsService;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Access to an item collection belonging to a plan or plan template.
 *
 * <p>For a plan, navigate through {@link PlanPath#items()}; for a template,
 * use {@link PlanTemplatePath#items()}. The same service interface is scoped
 * to the selected parent URL. Its collection reads return one page. The
 * operations available at each parent path depend on the server's contract.</p>
 */
public class ItemsPath {

    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public ItemsPath(ApiClient client) {
        this.client = client;
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link ItemsService} interface for this path
     */
    public ItemsService api() {
        return client.create(ItemsService.class);
    }
}
