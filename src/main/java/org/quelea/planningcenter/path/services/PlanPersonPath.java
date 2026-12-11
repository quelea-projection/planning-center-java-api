package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class PlanPersonPath {
    private final Retrofit retrofit;
    public PlanPersonTimesPath times() { return new PlanPersonTimesPath(RetrofitUtil.appendPath(retrofit, "plan_person_times/")); }
    public PlanPersonTimePath time(String id) { return new PlanPersonTimePath(RetrofitUtil.appendPath(retrofit, "plan_person_times/" + id + "/")); }
}
