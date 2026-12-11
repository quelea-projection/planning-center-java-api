package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ZoomsService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ZoomsPath {
    private final Retrofit retrofit;
    public ZoomsService api() { return retrofit.create(ZoomsService.class); }
}
