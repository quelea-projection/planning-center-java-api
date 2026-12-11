package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SignupSheetMetadataCollectionService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class SignupSheetMetadataCollectionPath {
    private final Retrofit retrofit;
    public SignupSheetMetadataCollectionService api() { return retrofit.create(SignupSheetMetadataCollectionService.class); }
}
