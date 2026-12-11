package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TimePreferenceOptionService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class TimePreferenceOptionPath {
    private final Retrofit retrofit;
    public TimePreferenceOptionService api() { return retrofit.create(TimePreferenceOptionService.class); }
}
