package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ScheduledPeopleService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class ScheduledPeoplePath {
    private final Retrofit retrofit;
    public ScheduledPeopleService api() { return retrofit.create(ScheduledPeopleService.class); }
}
