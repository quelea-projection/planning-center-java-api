package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanNoteCategoryService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PlanNoteCategoryPath {
    private final Retrofit retrofit;
    public PlanNoteCategoryService api() { return retrofit.create(PlanNoteCategoryService.class); }
}
