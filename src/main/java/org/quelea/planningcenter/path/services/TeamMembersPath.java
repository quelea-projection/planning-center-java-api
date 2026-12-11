package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.service.services.TeamMembersService;

@AllArgsConstructor
public class TeamMembersPath {
    private final Retrofit retrofit;

    public TeamMembersService api() { return retrofit.create(TeamMembersService.class); }
}
