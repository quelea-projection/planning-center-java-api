package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.MediaScheduleService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class MediaSchedulePath {
    private final Retrofit retrofit;
    public MediaScheduleService api() { return retrofit.create(MediaScheduleService.class); }
}
