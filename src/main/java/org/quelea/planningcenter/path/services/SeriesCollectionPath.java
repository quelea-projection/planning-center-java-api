package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SeriesCollectionService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class SeriesCollectionPath {
    private final Retrofit retrofit;
    public SeriesCollectionService api() { return retrofit.create(SeriesCollectionService.class); }
}
