package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PersonService;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
@AllArgsConstructor
public class PersonPath {
    private final Retrofit retrofit;
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    public PersonTeamPositionAssignmentsPath positionAssignments() { return new PersonTeamPositionAssignmentsPath(RetrofitUtil.appendPath(retrofit, "person_team_position_assignments/")); }
    public PersonService api() { return retrofit.create(PersonService.class); }
}
