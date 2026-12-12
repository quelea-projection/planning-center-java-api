package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TeamPositionService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class TeamPositionPath {
    private final Retrofit retrofit;
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/" + id + "/")); }
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
    public PersonTeamPositionAssignmentsPath positionAssignments() { return new PersonTeamPositionAssignmentsPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/")); }
    public PersonTeamPositionAssignmentPath positionAssignment(String id) { return new PersonTeamPositionAssignmentPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/" + id + "/")); }
    public TeamPositionService api() { return retrofit.create(TeamPositionService.class); }
}
