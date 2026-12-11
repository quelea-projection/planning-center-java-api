package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanTimeService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;

@AllArgsConstructor
public class PlanTimePath {
    private final Retrofit retrofit;
    public SplitTeamRehearsalAssignmentsPath rehearsalAssignments() { return new SplitTeamRehearsalAssignmentsPath(RetrofitUtil.appendPath(retrofit, "split_team_rehearsal_assignments/")); }
    public SplitTeamRehearsalAssignmentPath rehearsalAssignment(String id) { return new SplitTeamRehearsalAssignmentPath(RetrofitUtil.appendPath(retrofit, "split_team_rehearsal_assignments/" + id + "/")); }
    public PlanTimeService api() { return retrofit.create(PlanTimeService.class); }
}
