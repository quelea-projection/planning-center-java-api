package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.MediaSchedulesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class MediaSchedulesPath {
    private final Retrofit retrofit;
    public MediaSchedulesService api() { return retrofit.create(MediaSchedulesService.class); }
}
