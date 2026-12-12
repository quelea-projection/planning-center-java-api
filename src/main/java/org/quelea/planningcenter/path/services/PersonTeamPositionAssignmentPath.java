package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PersonTeamPositionAssignmentService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class PersonTeamPositionAssignmentPath {
    private final Retrofit retrofit;
    public PersonPath person(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "person/" + id + "/")); }
    public TeamPositionPath teamPosition(String id) { return new TeamPositionPath(RetrofitUtil.appendPath(retrofit, "team_position/" + id + "/")); }
    public PersonPath person() { return new PersonPath(RetrofitUtil.appendPath(retrofit, "person/")); }
    public TeamPositionPath teamPosition() { return new TeamPositionPath(RetrofitUtil.appendPath(retrofit, "team_position/")); }
    public PersonTeamPositionAssignmentService api() { return retrofit.create(PersonTeamPositionAssignmentService.class); }
}
