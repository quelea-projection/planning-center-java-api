package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TeamLeadersService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class TeamLeadersPath {
    private final Retrofit retrofit;
    public TeamLeadersService api() { return retrofit.create(TeamLeadersService.class); }
}
