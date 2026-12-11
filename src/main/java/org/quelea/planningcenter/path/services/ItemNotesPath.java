package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemNotesService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ItemNotesPath {
    private final Retrofit retrofit;
    public ItemNotesService api() { return retrofit.create(ItemNotesService.class); }
}
