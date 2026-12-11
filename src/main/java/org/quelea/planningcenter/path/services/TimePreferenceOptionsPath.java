package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TimePreferenceOptionsService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class TimePreferenceOptionsPath {
    private final Retrofit retrofit;
    public TimePreferenceOptionsService api() { return retrofit.create(TimePreferenceOptionsService.class); }
}
