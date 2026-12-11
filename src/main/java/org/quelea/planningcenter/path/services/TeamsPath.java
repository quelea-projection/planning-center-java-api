package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.service.services.TeamsService;
@AllArgsConstructor
public class TeamsPath {
    private final Retrofit retrofit;
    public TeamsService api() { return retrofit.create(TeamsService.class); }
}
