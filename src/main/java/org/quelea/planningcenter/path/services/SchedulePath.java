package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ScheduleService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class SchedulePath {
    private final Retrofit retrofit;
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/" + id + "/")); }
    public ScheduleService api() { return retrofit.create(ScheduleService.class); }
    public PlanTimesPath planTimes() { return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "plan_times/")); }
    public PlanTimePath planTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "plan_times/" + id + "/")); }
    public PlanTimesPath declinedPlanTimes() { return new PlanTimesPath(RetrofitUtil.appendPath(retrofit, "declined_plan_times/")); }
    public PlanTimePath declinedPlanTime(String id) { return new PlanTimePath(RetrofitUtil.appendPath(retrofit, "declined_plan_times/" + id + "/")); }
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
}
