package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ServiceTypeService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ServiceTypePath {

    private final Retrofit retrofit;

    public TeamPositionsPath teamPositions() { return new TeamPositionsPath(RetrofitUtil.appendPath(retrofit, "team_positions/")); }
    public TeamPositionPath teamPosition(String id) { return new TeamPositionPath(RetrofitUtil.appendPath(retrofit, "team_positions/" + id + "/")); }
    public TimePreferenceOptionsPath timePreferenceOptions() { return new TimePreferenceOptionsPath(RetrofitUtil.appendPath(retrofit, "time_preference_options/")); }
    public TimePreferenceOptionPath timePreferenceOption(String id) { return new TimePreferenceOptionPath(RetrofitUtil.appendPath(retrofit, "time_preference_options/" + id + "/")); }
    public PlanPersonTimesPath planPersonTimes() { return new PlanPersonTimesPath(RetrofitUtil.appendPath(retrofit, "plan_person_times/")); }
    public PlanPersonTimePath planPersonTime(String id) { return new PlanPersonTimePath(RetrofitUtil.appendPath(retrofit, "plan_person_times/" + id + "/")); }
    public PublicViewsPath publicViews() { return new PublicViewsPath(RetrofitUtil.appendPath(retrofit, "public_view/")); }
    public PublicViewPath publicView(String id) { return new PublicViewPath(RetrofitUtil.appendPath(retrofit, "public_view/" + id + "/")); }
    public ItemNoteCategoriesPath itemNoteCategories() { return new ItemNoteCategoriesPath(RetrofitUtil.appendPath(retrofit, "item_note_categories/")); }
    public ItemNoteCategoryPath itemNoteCategory(String id) { return new ItemNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "item_note_categories/" + id + "/")); }
    public AttachmentsPath attachments() { return new AttachmentsPath(RetrofitUtil.appendPath(retrofit, "attachments/")); }
    public LiveControllersPath liveControllers() { return new LiveControllersPath(RetrofitUtil.appendPath(retrofit, "live_controllers/")); }
    public LiveControllerPath liveController(String id) { return new LiveControllerPath(RetrofitUtil.appendPath(retrofit, "live_controllers/" + id + "/")); }
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "teams/" + id + "/")); }
    public TeamsPath teams() { return new TeamsPath(RetrofitUtil.appendPath(retrofit, "teams/")); }
    public PlanTimesPath planTimes() {
        return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "plan_times/"));
    }

    public PlanTimePath planTime(String id) {
        return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "plan_times/" + id + "/"));
    }

    public PlanTemplatesPath planTemplates() {
        return new PlanTemplatesPath(RetrofitUtil.appendPath(retrofit, "plan_templates/"));
    }

    public PlanTemplatePath planTemplate(String id) {
        return new PlanTemplatePath(RetrofitUtil.appendPath(retrofit, "plan_templates/" + id + "/"));
    }

    public PlanNoteCategoryPath planNoteCategory(String id) {
        return new PlanNoteCategoryPath(RetrofitUtil.appendPath(retrofit, "plan_note_categories/" + id + "/"));
    }

    public PlanNoteCategoriesPath planNoteCategories() {
        return new PlanNoteCategoriesPath(RetrofitUtil.appendPath(retrofit, "plan_note_categories/"));
    }

    /** Includes deleted plans when used with the documented deleted filter. */
    public PlansPath unscopedPlans() { return new PlansPath(RetrofitUtil.appendPath(retrofit, "unscoped_plans/")); }
    public PlanPath unscopedPlan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "unscoped_plans/" + id + "/")); }
    public PlansPath plans() {
        return new PlansPath(RetrofitUtil.appendPath(retrofit, "plans/"));
    }

    public PlanPath plan(String id) {
        return new PlanPath(RetrofitUtil.appendPath(retrofit, "plans/" + id + "/"));
    }

    public ServiceTypeService api() {
        return retrofit.create(ServiceTypeService.class);
    }

}
