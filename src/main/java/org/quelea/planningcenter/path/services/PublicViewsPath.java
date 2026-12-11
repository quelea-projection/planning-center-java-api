package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PublicViewsService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PublicViewsPath {
    private final Retrofit retrofit;
    public PublicViewsService api() { return retrofit.create(PublicViewsService.class); }
}
