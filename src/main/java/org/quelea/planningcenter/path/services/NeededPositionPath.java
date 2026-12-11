package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.NeededPositionService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class NeededPositionPath {
    private final Retrofit retrofit;
    public NeededPositionService api() { return retrofit.create(NeededPositionService.class); }
}
