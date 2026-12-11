package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanNoteCategoriesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanNoteCategoriesPath {
    private final Retrofit retrofit;
    public PlanNoteCategoriesService api() { return retrofit.create(PlanNoteCategoriesService.class); }
}
