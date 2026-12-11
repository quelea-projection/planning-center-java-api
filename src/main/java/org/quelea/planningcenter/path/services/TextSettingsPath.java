package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.TextSettingsService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class TextSettingsPath {
    private final Retrofit retrofit;
    public TextSettingsService api() { return retrofit.create(TextSettingsService.class); }
}
