package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanNoteService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanNotePath {
    private final Retrofit retrofit;
    public PlanNoteService api() { return retrofit.create(PlanNoteService.class); }
}
