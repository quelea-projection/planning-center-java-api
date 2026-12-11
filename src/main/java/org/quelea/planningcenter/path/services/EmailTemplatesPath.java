package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.EmailTemplatesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class EmailTemplatesPath {
    private final Retrofit retrofit;
    public EmailTemplatesService api() { return retrofit.create(EmailTemplatesService.class); }
}
