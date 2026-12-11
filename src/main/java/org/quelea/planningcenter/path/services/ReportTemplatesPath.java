package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ReportTemplatesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ReportTemplatesPath {
    private final Retrofit retrofit;
    public ReportTemplatesService api() { return retrofit.create(ReportTemplatesService.class); }
}
