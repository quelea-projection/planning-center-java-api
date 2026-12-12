package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SplitTeamRehearsalAssignmentService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class SplitTeamRehearsalAssignmentPath {
    private final Retrofit retrofit;
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/" + id + "/")); }
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
    public SplitTeamRehearsalAssignmentService api() { return retrofit.create(SplitTeamRehearsalAssignmentService.class); }
}
