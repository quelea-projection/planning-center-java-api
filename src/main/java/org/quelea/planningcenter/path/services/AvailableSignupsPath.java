package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.AvailableSignupsService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class AvailableSignupsPath {
    private final Retrofit retrofit;
    public AvailableSignupsService api() { return retrofit.create(AvailableSignupsService.class); }
}
