package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemTimesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ItemTimesPath {
    private final Retrofit retrofit;
    public ItemTimesService api() { return retrofit.create(ItemTimesService.class); }
}
