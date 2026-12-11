package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ContributorsService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class ContributorsPath {
    private final Retrofit retrofit;
    public ContributorsService api() { return retrofit.create(ContributorsService.class); }
}
