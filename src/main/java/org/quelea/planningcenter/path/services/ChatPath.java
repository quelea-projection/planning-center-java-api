package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ChatService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ChatPath {
    private final Retrofit retrofit;
    public ChatService api() { return retrofit.create(ChatService.class); }
}
