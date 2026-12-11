package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.EmailsService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class EmailsPath {
    private final Retrofit retrofit;
    public EmailsService api() { return retrofit.create(EmailsService.class); }
}
