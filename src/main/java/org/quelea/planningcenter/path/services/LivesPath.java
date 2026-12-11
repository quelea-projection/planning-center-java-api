package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.LivesService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class LivesPath {
    private final Retrofit retrofit;
    public LivesService api() { return retrofit.create(LivesService.class); }
}
