package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SongScheduleService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class SongSchedulePath {
    private final Retrofit retrofit;
    public SongScheduleService api() { return retrofit.create(SongScheduleService.class); }
}
