package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ScheduledPersonService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class ScheduledPersonPath {
    private final Retrofit retrofit;
    public ScheduledPersonService api() { return retrofit.create(ScheduledPersonService.class); }
}
