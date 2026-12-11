package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TagsService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class TagsPath {
    private final Retrofit retrofit;
    public TagsService api() { return retrofit.create(TagsService.class); }
}
