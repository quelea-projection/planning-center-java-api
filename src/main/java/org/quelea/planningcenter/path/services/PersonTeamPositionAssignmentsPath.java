package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PersonTeamPositionAssignmentsService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class PersonTeamPositionAssignmentsPath {
    private final Retrofit retrofit;
    public PersonTeamPositionAssignmentsService api() { return retrofit.create(PersonTeamPositionAssignmentsService.class); }
}
