package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.TeamService;
@AllArgsConstructor
public class TeamPath {
    private final Retrofit retrofit;
    public TeamPositionsPath positions() { return new TeamPositionsPath(RetrofitUtil.appendPath(retrofit, "team_positions/")); }
    public PersonTeamPositionAssignmentsPath positionAssignments() { return new PersonTeamPositionAssignmentsPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/")); }
    public TeamService api() { return retrofit.create(TeamService.class); }
}
