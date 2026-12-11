package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.AttachmentTypeService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class AttachmentTypePath {
    private final Retrofit retrofit;
    public AttachmentTypeService api() { return retrofit.create(AttachmentTypeService.class); }
}
