package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ItemsService;
import retrofit2.Retrofit;

/**
 * Access to an item collection belonging to a plan or plan template.
 *
 * <p>For a plan, navigate through {@link PlanPath#items()}; for a template,
 * use {@link PlanTemplatePath#items()}. The same service interface is scoped
 * to the selected parent URL. Its collection reads return one page. The
 * operations available at each parent path depend on the server's contract.</p>
 */
public class ItemsPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public ItemsPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link ItemsService} interface for this path
     */
    public ItemsService api() {
        return retrofit.create(ItemsService.class);
    }
}
