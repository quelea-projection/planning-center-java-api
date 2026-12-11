package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SchedulingPreferenceService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class SchedulingPreferencePath {
    private final Retrofit retrofit;
    public SchedulingPreferenceService api() { return retrofit.create(SchedulingPreferenceService.class); }
}
