package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TagGroupService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class TagGroupPath {
    private final Retrofit retrofit;
    public TagPath tag(String id) { return new TagPath(RetrofitUtil.appendPath(retrofit, "tags/" + id + "/")); }
    public TagsPath tags() { return new TagsPath(RetrofitUtil.appendPath(retrofit, "tags/")); }
    public FolderPath folder(String id) { return new FolderPath(RetrofitUtil.appendPath(retrofit, "folder/" + id + "/")); }
    public FolderPath folder() { return new FolderPath(RetrofitUtil.appendPath(retrofit, "folder/")); }
    public TagGroupService api() { return retrofit.create(TagGroupService.class); }
}
