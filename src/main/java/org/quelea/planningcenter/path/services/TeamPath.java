package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.service.services.TeamService;
@AllArgsConstructor
public class TeamPath {
    private final Retrofit retrofit;
    public TeamService api() { return retrofit.create(TeamService.class); }
}
