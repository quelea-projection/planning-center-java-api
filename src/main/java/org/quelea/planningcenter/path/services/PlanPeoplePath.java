package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PlanPeopleService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class PlanPeoplePath {
    private final Retrofit retrofit;
    public PlanPeopleService api() { return retrofit.create(PlanPeopleService.class); }
}
