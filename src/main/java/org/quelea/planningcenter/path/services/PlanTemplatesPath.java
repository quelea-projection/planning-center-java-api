package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanTemplatesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanTemplatesPath {
    private final Retrofit retrofit;
    public PlanTemplatesService api() { return retrofit.create(PlanTemplatesService.class); }
}
