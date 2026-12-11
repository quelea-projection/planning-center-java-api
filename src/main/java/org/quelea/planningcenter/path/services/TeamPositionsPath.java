package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TeamPositionsService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class TeamPositionsPath {
    private final Retrofit retrofit;
    public TeamPositionsService api() { return retrofit.create(TeamPositionsService.class); }
}
