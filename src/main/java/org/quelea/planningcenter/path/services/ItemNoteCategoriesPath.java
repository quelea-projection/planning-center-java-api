package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemNoteCategoriesService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ItemNoteCategoriesPath {
    private final Retrofit retrofit;
    public ItemNoteCategoriesService api() { return retrofit.create(ItemNoteCategoriesService.class); }
}
