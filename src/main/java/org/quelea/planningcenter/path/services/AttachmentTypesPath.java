package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.AttachmentTypesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class AttachmentTypesPath {
    private final Retrofit retrofit;
    public AttachmentTypesService api() { return retrofit.create(AttachmentTypesService.class); }
}
