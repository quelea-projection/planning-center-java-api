package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SignupSheetsService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class SignupSheetsPath {
    private final Retrofit retrofit;
    public SignupSheetsService api() { return retrofit.create(SignupSheetsService.class); }
}
