package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.CustomSlideService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class CustomSlidePath {
    private final Retrofit retrofit;
    public CustomSlideService api() { return retrofit.create(CustomSlideService.class); }
}
