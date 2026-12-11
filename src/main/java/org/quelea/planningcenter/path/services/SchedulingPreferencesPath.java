package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SchedulingPreferencesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class SchedulingPreferencesPath {
    private final Retrofit retrofit;
    public SchedulingPreferencesService api() { return retrofit.create(SchedulingPreferencesService.class); }
}
