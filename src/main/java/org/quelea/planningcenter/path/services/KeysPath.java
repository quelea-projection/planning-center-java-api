package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import retrofit2.Retrofit;
import org.quelea.planningcenter.util.RetrofitUtil;
import org.quelea.planningcenter.service.services.KeysService;

@AllArgsConstructor
public class KeysPath {
    private final Retrofit retrofit;

    public KeysService api() { return retrofit.create(KeysService.class); }
}
