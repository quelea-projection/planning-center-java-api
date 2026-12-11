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
    public PersonTeamPositionAssignmentPath positionAssignment(String id) { return new PersonTeamPositionAssignmentPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/" + id + "/")); }
    public TeamLeadersPath teamLeaders() { return new TeamLeadersPath(RetrofitUtil.appendPath(retrofit, "team_leaders/")); }
    public TeamLeaderPath teamLeader(String id) { return new TeamLeaderPath(RetrofitUtil.appendPath(retrofit, "team_leaders/" + id + "/")); }
    public PeoplePath people() { return new PeoplePath(RetrofitUtil.appendPath(retrofit, "people/")); }
    public PersonPath person(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "people/" + id + "/")); }
    public ServiceTypesPath serviceTypes() { return new ServiceTypesPath(RetrofitUtil.appendPath(retrofit, "service_types/")); }
    public ServiceTypePath serviceType(String id) { return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_types/" + id + "/")); }
    public TeamService api() { return retrofit.create(TeamService.class); }
}
