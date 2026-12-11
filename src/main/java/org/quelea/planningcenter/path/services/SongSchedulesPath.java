package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SongSchedulesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class SongSchedulesPath {
    private final Retrofit retrofit;
    public SongSchedulesService api() { return retrofit.create(SongSchedulesService.class); }
}
