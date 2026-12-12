package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
import org.quelea.planningcenter.service.services.PlanPersonService;
@AllArgsConstructor
public class PlanPersonPath {
    private final Retrofit retrofit;
    public PlanPersonService api() { return retrofit.create(PlanPersonService.class); }
    public PersonPath person() { return new PersonPath(RetrofitUtil.appendPath(retrofit, "person/")); }
    public PlanPath plan() { return new PlanPath(RetrofitUtil.appendPath(retrofit, "plan/")); }
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
    public PlanTimesPath planTimes() { return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "plan_times/")); }
    public PlanTimesPath declinedPlanTimes() { return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "declined_plan_times/")); }
    public PlanTimePath planTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "plan_times/" + id + "/")); }
    public PlanTimePath declinedPlanTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "declined_plan_times/" + id + "/")); }
    public PersonPath person(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "person/" + id + "/")); }
    public PlanPath plan(String id) { return new PlanPath(RetrofitUtil.appendPath(retrofit, "plan/" + id + "/")); }
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/" + id + "/")); }
    public PlanPersonTimesPath times() { return new PlanPersonTimesPath(RetrofitUtil.appendPath(retrofit, "plan_person_times/")); }
    public PlanPersonTimePath time(String id) { return new PlanPersonTimePath(RetrofitUtil.appendPath(retrofit, "plan_person_times/" + id + "/")); }
}
