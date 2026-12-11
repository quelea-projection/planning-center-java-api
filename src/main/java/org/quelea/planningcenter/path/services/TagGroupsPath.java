package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TagGroupsService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class TagGroupsPath {
    private final Retrofit retrofit;
    public TagGroupsService api() { return retrofit.create(TagGroupsService.class); }
}
