package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TeamLeaderService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class TeamLeaderPath {
    private final Retrofit retrofit;
    public PeoplePath people() { return new PeoplePath(RetrofitUtil.appendPath(retrofit, "people/")); }
    public PersonPath person(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "people/" + id + "/")); }
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/" + id + "/")); }
    public TeamLeaderService api() { return retrofit.create(TeamLeaderService.class); }
}
