package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanNotesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanNotesPath {
    private final Retrofit retrofit;
    public PlanNotesService api() { return retrofit.create(PlanNotesService.class); }
}
