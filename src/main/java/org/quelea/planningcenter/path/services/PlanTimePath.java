package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanTimeService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanTimePath {
    private final Retrofit retrofit;
    public PlanTimeService api() { return retrofit.create(PlanTimeService.class); }
}
