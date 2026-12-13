package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ServiceTypeService;
import org.quelea.planningcenter.util.ApiClientUtil;
import org.quelea.planningcenter.http.ApiClient;

/**
 * Navigation and service access for one Services service type.
 *
 * <p>Start at {@link OrganizationPath#serviceType(String)}. Use
 * {@link #plans()} for a page of plans, {@link #plan(String)} for one plan,
 * or {@link #planTemplates()} for templates. {@link #api()} provides
 * operations on the service type itself. These navigation methods construct
 * paths and do not send requests.</p>
 */
public class ServiceTypePath {

    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public ServiceTypePath(ApiClient client) {
        this.client = client;
    }

    /**
     * Navigates to the team positions path at {@code team_positions/} relative to this path.
     *
     * @return the team positions path scoped to the resulting URL
     */
    public TeamPositionsPath teamPositions() { return new TeamPositionsPath(ApiClientUtil.appendPath(client, "team_positions/")); }
    /**
     * Navigates to the team position path at {@code team_positions/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the team position path scoped to the resulting URL
     */
    public TeamPositionPath teamPosition(String id) { return new TeamPositionPath(ApiClientUtil.appendPath(client, "team_positions/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the time preference options path at {@code time_preference_options/} relative to this path.
     *
     * @return the time preference options path scoped to the resulting URL
     */
    public TimePreferenceOptionsPath timePreferenceOptions() { return new TimePreferenceOptionsPath(ApiClientUtil.appendPath(client, "time_preference_options/")); }
    /**
     * Navigates to the time preference option path at {@code time_preference_options/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the time preference option path scoped to the resulting URL
     */
    public TimePreferenceOptionPath timePreferenceOption(String id) { return new TimePreferenceOptionPath(ApiClientUtil.appendPath(client, "time_preference_options/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plan person times path at {@code plan_person_times/} relative to this path.
     *
     * @return the plan person times path scoped to the resulting URL
     */
    public PlanPersonTimesPath planPersonTimes() { return new PlanPersonTimesPath(ApiClientUtil.appendPath(client, "plan_person_times/")); }
    /**
     * Navigates to the plan person time path at {@code plan_person_times/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan person time path scoped to the resulting URL
     */
    public PlanPersonTimePath planPersonTime(String id) { return new PlanPersonTimePath(ApiClientUtil.appendPath(client, "plan_person_times/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the public views path at {@code public_view/} relative to this path.
     *
     * @return the public views path scoped to the resulting URL
     */
    public PublicViewsPath publicViews() { return new PublicViewsPath(ApiClientUtil.appendPath(client, "public_view/")); }
    /**
     * Navigates to the public view path at {@code public_view/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the public view path scoped to the resulting URL
     */
    public PublicViewPath publicView(String id) { return new PublicViewPath(ApiClientUtil.appendPath(client, "public_view/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the item note categories path at {@code item_note_categories/} relative to this path.
     *
     * @return the item note categories path scoped to the resulting URL
     */
    public ItemNoteCategoriesPath itemNoteCategories() { return new ItemNoteCategoriesPath(ApiClientUtil.appendPath(client, "item_note_categories/")); }
    /**
     * Navigates to the item note category path at {@code item_note_categories/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the item note category path scoped to the resulting URL
     */
    public ItemNoteCategoryPath itemNoteCategory(String id) { return new ItemNoteCategoryPath(ApiClientUtil.appendPath(client, "item_note_categories/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the attachments path at {@code attachments/} relative to this path.
     *
     * @return the attachments path scoped to the resulting URL
     */
    public AttachmentsPath attachments() { return new AttachmentsPath(ApiClientUtil.appendPath(client, "attachments/")); }
    /**
     * Navigates to the live controllers path at {@code live_controllers/} relative to this path.
     *
     * @return the live controllers path scoped to the resulting URL
     */
    public LiveControllersPath liveControllers() { return new LiveControllersPath(ApiClientUtil.appendPath(client, "live_controllers/")); }
    /**
     * Navigates to the live controller path at {@code live_controllers/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the live controller path scoped to the resulting URL
     */
    public LiveControllerPath liveController(String id) { return new LiveControllerPath(ApiClientUtil.appendPath(client, "live_controllers/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the team path at {@code teams/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team(String id) { return new TeamPath(ApiClientUtil.appendPath(client, "teams/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the teams path at {@code teams/} relative to this path.
     *
     * @return the teams path scoped to the resulting URL
     */
    public TeamsPath teams() { return new TeamsPath(ApiClientUtil.appendPath(client, "teams/")); }
    /**
     * Navigates to the plan times path at {@code plan_times/} relative to this path.
     *
     * @return the plan times path scoped to the resulting URL
     */
    public PlanTimesPath planTimes() {
        return new PlanTimesPath(ApiClientUtil.appendPath(client, "plan_times/"));
    }

    /**
     * Navigates to the plan time path at {@code plan_times/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan time path scoped to the resulting URL
     */
    public PlanTimePath planTime(String id) {
        return new PlanTimePath(ApiClientUtil.appendPath(client, "plan_times/" + ApiClientUtil.pathSegment(id) + "/"));
    }

    /**
     * Navigates to the plan templates path at {@code plan_templates/} relative to this path.
     *
     * @return the plan templates path scoped to the resulting URL
     */
    public PlanTemplatesPath planTemplates() {
        return new PlanTemplatesPath(ApiClientUtil.appendPath(client, "plan_templates/"));
    }

    /**
     * Navigates to the plan template path at {@code plan_templates/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan template path scoped to the resulting URL
     */
    public PlanTemplatePath planTemplate(String id) {
        return new PlanTemplatePath(ApiClientUtil.appendPath(client, "plan_templates/" + ApiClientUtil.pathSegment(id) + "/"));
    }

    /**
     * Navigates to the plan note category path at {@code plan_note_categories/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan note category path scoped to the resulting URL
     */
    public PlanNoteCategoryPath planNoteCategory(String id) {
        return new PlanNoteCategoryPath(ApiClientUtil.appendPath(client, "plan_note_categories/" + ApiClientUtil.pathSegment(id) + "/"));
    }

    /**
     * Navigates to the plan note categories path at {@code plan_note_categories/} relative to this path.
     *
     * @return the plan note categories path scoped to the resulting URL
     */
    public PlanNoteCategoriesPath planNoteCategories() {
        return new PlanNoteCategoriesPath(ApiClientUtil.appendPath(client, "plan_note_categories/"));
    }

    /**
     * Navigates to the plans path at {@code unscoped_plans/} relative to this path.
     *
     * <p>This path can include deleted plans when used with the documented
     * deleted filter. See {@link #plans()} for the ordinary plan collection.</p>
     *
     * @return the plans path scoped to the resulting URL
     */
    public PlansPath unscopedPlans() { return new PlansPath(ApiClientUtil.appendPath(client, "unscoped_plans/")); }
    /**
     * Navigates to the plan path at {@code unscoped_plans/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath unscopedPlan(String id) { return new PlanPath(ApiClientUtil.appendPath(client, "unscoped_plans/" + ApiClientUtil.pathSegment(id) + "/")); }
    /**
     * Navigates to the plans path at {@code plans/} relative to this path.
     *
     * @return the plans path scoped to the resulting URL
     */
    public PlansPath plans() {
        return new PlansPath(ApiClientUtil.appendPath(client, "plans/"));
    }

    /**
     * Navigates to the plan path at {@code plans/{id}/} relative to this path.
     *
     * @param id unencoded resource identifier, encoded as one URL path segment
     * @return the plan path scoped to the resulting URL
     */
    public PlanPath plan(String id) {
        return new PlanPath(ApiClientUtil.appendPath(client, "plans/" + ApiClientUtil.pathSegment(id) + "/"));
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link ServiceTypeService} interface for this path
     */
    public ServiceTypeService api() {
        return client.create(ServiceTypeService.class);
    }

}
