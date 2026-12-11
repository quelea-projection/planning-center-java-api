package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemTimeService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class ItemTimePath {
    private final Retrofit retrofit;
    public ItemTimeService api() { return retrofit.create(ItemTimeService.class); }
}
