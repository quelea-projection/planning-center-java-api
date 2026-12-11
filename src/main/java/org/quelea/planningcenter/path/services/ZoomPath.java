package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ZoomService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ZoomPath {
    private final Retrofit retrofit;
    public ZoomService api() { return retrofit.create(ZoomService.class); }
}
