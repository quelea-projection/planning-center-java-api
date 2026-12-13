package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.LiveService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Navigation and service access for live resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class LivePath {
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public LivePath(ApiClient client) {
        this.client = client;
    }
    /**
     * Navigates to the person path at {@code controller/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the person path scoped to the resulting URL
     */
    public PersonPath controller(String id) { return new PersonPath(ApiClientUtil.appendPath(client, "controller/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the item time path at {@code current_item_time/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath currentItemTime(String id) { return new ItemTimePath(ApiClientUtil.appendPath(client, "current_item_time/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the item time path at {@code next_item_time/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath nextItemTime(String id) { return new ItemTimePath(ApiClientUtil.appendPath(client, "next_item_time/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the item path at {@code items/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the item path scoped to the resulting URL
     */
    public ItemPath item(String id) { return new ItemPath(ApiClientUtil.appendPath(client, "items/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the service type path at {@code service_type/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType(String id) { return new ServiceTypePath(ApiClientUtil.appendPath(client, "service_type/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan path at {@code watchable_plans/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath watchablePlan(String id) { return new PlanPath(ApiClientUtil.appendPath(client, "watchable_plans/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link LiveService} interface for this path
     */
    public LiveService api() { return client.create(LiveService.class); }
    /**
     * Navigates to the person path at {@code controller/} relative to this path.
     *
     * @return the person path scoped to the resulting URL
     */
    public PersonPath controller() { return new PersonPath(ApiClientUtil.appendPath(client, "controller/")); }
    /**
     * Navigates to the item time path at {@code current_item_time/} relative to this path.
     *
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath currentItemTime() { return new ItemTimePath(ApiClientUtil.appendPath(client, "current_item_time/")); }
    /**
     * Navigates to the item time path at {@code next_item_time/} relative to this path.
     *
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath nextItemTime() { return new ItemTimePath(ApiClientUtil.appendPath(client, "next_item_time/")); }
    /**
     * Navigates to the items path at {@code items/} relative to this path.
     *
     * @return the items path scoped to the resulting URL
     */
    public ItemsPath items() { return new ItemsPath(ApiClientUtil.appendPath(client, "items/")); }
    /**
     * Navigates to the service type path at {@code service_type/} relative to this path.
     *
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType() { return new ServiceTypePath(ApiClientUtil.appendPath(client, "service_type/")); }
    /**
     * Navigates to the plans path at {@code watchable_plans/} relative to this path.
     *
     * @return the plans path scoped to the resulting URL
     */
    public PlansPath watchablePlans() { return new PlansPath(ApiClientUtil.appendPath(client, "watchable_plans/")); }
}
