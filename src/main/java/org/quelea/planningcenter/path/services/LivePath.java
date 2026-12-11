package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.LiveService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class LivePath {
    private final Retrofit retrofit;
    public LiveService api() { return retrofit.create(LiveService.class); }
    public PersonPath controller() { return new PersonPath(RetrofitUtil.appendPath(retrofit, "controller/")); }
    public ItemTimePath currentItemTime() { return new ItemTimePath(RetrofitUtil.appendPath(retrofit, "current_item_time/")); }
    public ItemTimePath nextItemTime() { return new ItemTimePath(RetrofitUtil.appendPath(retrofit, "next_item_time/")); }
    public ItemsPath items() { return new ItemsPath(RetrofitUtil.appendPath(retrofit, "items/")); }
    public ServiceTypePath serviceType() { return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_type/")); }
    public PlansPath watchablePlans() { return new PlansPath(RetrofitUtil.appendPath(retrofit, "watchable_plans/")); }
}
