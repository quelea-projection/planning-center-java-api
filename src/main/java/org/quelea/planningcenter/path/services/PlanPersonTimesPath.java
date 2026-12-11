package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanPersonTimesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanPersonTimesPath {
    private final Retrofit retrofit;
    public PlanPersonTimesService api() { return retrofit.create(PlanPersonTimesService.class); }
}
