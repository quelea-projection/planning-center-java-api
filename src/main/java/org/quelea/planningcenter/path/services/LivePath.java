package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.LiveService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Navigation and service access for live resources in the current Services scope.
 *
 * <p>Obtain an instance from the client or another path; call {@link #api()} to create
 * requests for this URL. Navigation itself does not contact the server.
 */
public class LivePath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public LivePath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Navigates to the person path at {@code controller/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the person path scoped to the resulting URL
     */
    public PersonPath controller(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "controller/" + id + "/")); }
    /**
     * Navigates to the item time path at {@code current_item_time/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath currentItemTime(String id) { return new ItemTimePath(RetrofitUtil.appendPath(retrofit, "current_item_time/" + id + "/")); }
    /**
     * Navigates to the item time path at {@code next_item_time/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath nextItemTime(String id) { return new ItemTimePath(RetrofitUtil.appendPath(retrofit, "next_item_time/" + id + "/")); }
    /**
     * Navigates to the item path at {@code items/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the item path scoped to the resulting URL
     */
    public ItemPath item(String id) { return new ItemPath(RetrofitUtil.appendPath(retrofit, "items/" + id + "/")); }
    /**
     * Navigates to the service type path at {@code service_type/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType(String id) { return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_type/" + id + "/")); }
    /**
     * Navigates to the plan path at {@code watchable_plans/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath watchablePlan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "watchable_plans/" + id + "/")); }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link LiveService} interface for this path
     */
    public LiveService api() { return retrofit.create(LiveService.class); }
    /**
     * Navigates to the person path at {@code controller/} relative to this path.
     *
     * @return the person path scoped to the resulting URL
     */
    public PersonPath controller() { return new PersonPath(RetrofitUtil.appendPath(retrofit, "controller/")); }
    /**
     * Navigates to the item time path at {@code current_item_time/} relative to this path.
     *
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath currentItemTime() { return new ItemTimePath(RetrofitUtil.appendPath(retrofit, "current_item_time/")); }
    /**
     * Navigates to the item time path at {@code next_item_time/} relative to this path.
     *
     * @return the item time path scoped to the resulting URL
     */
    public ItemTimePath nextItemTime() { return new ItemTimePath(RetrofitUtil.appendPath(retrofit, "next_item_time/")); }
    /**
     * Navigates to the items path at {@code items/} relative to this path.
     *
     * @return the items path scoped to the resulting URL
     */
    public ItemsPath items() { return new ItemsPath(RetrofitUtil.appendPath(retrofit, "items/")); }
    /**
     * Navigates to the service type path at {@code service_type/} relative to this path.
     *
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType() { return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_type/")); }
    /**
     * Navigates to the plans path at {@code watchable_plans/} relative to this path.
     *
     * @return the plans path scoped to the resulting URL
     */
    public PlansPath watchablePlans() { return new PlansPath(RetrofitUtil.appendPath(retrofit, "watchable_plans/")); }
}
