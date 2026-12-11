package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TeamPositionService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class TeamPositionPath {
    private final Retrofit retrofit;
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    public TeamPath team() { return new TeamPath(RetrofitUtil.appendPath(retrofit, "team/")); }
    public TeamPositionService api() { return retrofit.create(TeamPositionService.class); }
}
