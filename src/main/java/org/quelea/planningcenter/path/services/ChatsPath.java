package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ChatsService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ChatsPath {
    private final Retrofit retrofit;
    public ChatsService api() { return retrofit.create(ChatsService.class); }
}
