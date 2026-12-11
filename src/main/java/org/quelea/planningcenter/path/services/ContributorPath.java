package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ContributorService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class ContributorPath {
    private final Retrofit retrofit;
    public ContributorService api() { return retrofit.create(ContributorService.class); }
}
