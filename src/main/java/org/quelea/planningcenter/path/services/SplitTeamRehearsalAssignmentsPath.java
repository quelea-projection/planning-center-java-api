package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SplitTeamRehearsalAssignmentsService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class SplitTeamRehearsalAssignmentsPath {
    private final Retrofit retrofit;
    public SplitTeamRehearsalAssignmentsService api() { return retrofit.create(SplitTeamRehearsalAssignmentsService.class); }
}
