package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.LiveControllersService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class LiveControllersPath {
    private final Retrofit retrofit;
    public LiveControllersService api() { return retrofit.create(LiveControllersService.class); }
}
