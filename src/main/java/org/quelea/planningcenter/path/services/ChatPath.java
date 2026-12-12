package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ChatService;
import retrofit2.Retrofit;

/**
 * Access to one Services chat at the selected path.
 *
 * <p>Planning Center's published references disagree on whether the parent
 * path is singular or plural. The library exposes both
 * {@link OrganizationPath#chat(String)} and {@link OrganizationPath#chats(String)};
 * their live-server behavior has not been verified. Chat fields must be
 * explicitly requested through sparse fieldsets.</p>
 */
public class ChatPath {
    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public ChatPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link ChatService} interface for this path
     */
    public ChatService api() { return retrofit.create(ChatService.class); }
}
