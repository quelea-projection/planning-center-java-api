package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.EmailTemplateService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class EmailTemplatePath {
    private final Retrofit retrofit;
    public EmailTemplateService api() { return retrofit.create(EmailTemplateService.class); }
}
