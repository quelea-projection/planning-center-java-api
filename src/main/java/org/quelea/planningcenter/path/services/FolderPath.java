package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.FolderService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class FolderPath {
    private final Retrofit retrofit;
    public FolderService api() { return retrofit.create(FolderService.class); }
    public FolderPath folder(String id) { return new FolderPath(RetrofitUtil.appendPath(retrofit, "folders/" + id + "/")); }
    public ServiceTypePath serviceType(String id) { return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_types/" + id + "/")); }
    public FoldersPath folders() { return new FoldersPath(RetrofitUtil.appendPath(retrofit, "folders/")); }
    public ServiceTypesPath serviceTypes() { return new ServiceTypesPath(RetrofitUtil.appendPath(retrofit, "service_types/")); }
}
