package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TextSettingService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class TextSettingPath {
    private final Retrofit retrofit;
    public TextSettingService api() { return retrofit.create(TextSettingService.class); }
}
