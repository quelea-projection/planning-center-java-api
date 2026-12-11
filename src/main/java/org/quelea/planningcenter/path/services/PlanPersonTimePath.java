package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanPersonTimeService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanPersonTimePath {
    private final Retrofit retrofit;
    public PlanPersonTimeService api() { return retrofit.create(PlanPersonTimeService.class); }
}
