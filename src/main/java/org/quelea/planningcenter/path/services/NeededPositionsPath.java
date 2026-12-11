package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.NeededPositionsService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class NeededPositionsPath {
    private final Retrofit retrofit;
    public NeededPositionsService api() { return retrofit.create(NeededPositionsService.class); }
}
