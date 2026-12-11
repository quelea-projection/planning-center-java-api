package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ReportTemplateService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ReportTemplatePath {
    private final Retrofit retrofit;
    public ReportTemplateService api() { return retrofit.create(ReportTemplateService.class); }
}
