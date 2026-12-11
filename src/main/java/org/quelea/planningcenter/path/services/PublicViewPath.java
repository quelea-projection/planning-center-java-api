package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PublicViewService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class PublicViewPath {
    private final Retrofit retrofit;
    public PublicViewService api() { return retrofit.create(PublicViewService.class); }
}
