package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.EmailService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class EmailPath {
    private final Retrofit retrofit;
    public EmailService api() { return retrofit.create(EmailService.class); }
}
