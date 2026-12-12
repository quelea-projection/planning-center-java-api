package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.LiveControllerService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class LiveControllerPath {
    private final Retrofit retrofit;
    public LiveControllerService api() { return retrofit.create(LiveControllerService.class); }
}
