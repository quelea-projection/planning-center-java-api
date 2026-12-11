package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.PersonService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class PersonPath {
    private final Retrofit retrofit;
    public PersonService api() { return retrofit.create(PersonService.class); }
}
