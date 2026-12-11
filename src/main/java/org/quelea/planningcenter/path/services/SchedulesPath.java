package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SchedulesService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class SchedulesPath {
    private final Retrofit retrofit;
    public SchedulesService api() { return retrofit.create(SchedulesService.class); }
}
