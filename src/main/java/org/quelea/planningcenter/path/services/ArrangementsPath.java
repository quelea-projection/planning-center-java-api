package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.ArrangementsService;

@AllArgsConstructor
public class ArrangementsPath {
    private final Retrofit retrofit;

    public ArrangementsService api() { return retrofit.create(ArrangementsService.class); }
}
