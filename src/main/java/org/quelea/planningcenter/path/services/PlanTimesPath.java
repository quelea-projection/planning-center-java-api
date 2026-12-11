package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.service.services.PlanTimesService;

@AllArgsConstructor
public class PlanTimesPath {
    private final Retrofit retrofit;

    public PlanTimesService api() { return retrofit.create(PlanTimesService.class); }
}
