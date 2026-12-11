package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemNoteCategoryService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ItemNoteCategoryPath {
    private final Retrofit retrofit;
    public ItemNoteCategoryService api() { return retrofit.create(ItemNoteCategoryService.class); }
}
