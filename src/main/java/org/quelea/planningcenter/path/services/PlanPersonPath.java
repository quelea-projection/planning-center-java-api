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
    public PlanPersonTimesPath times() { return new PlanPersonTimesPath(RetrofitUtil.appendPath(retrofit, "plan_person_times/")); }
    public PlanPersonTimePath time(String id) { return new PlanPersonTimePath(RetrofitUtil.appendPath(retrofit, "plan_person_times/" + id + "/")); }
}
