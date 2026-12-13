package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.ChatService;
import org.quelea.planningcenter.http.ApiClient;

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
    private final ApiClient client;

    /**
     * Creates a path representing the supplied API client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param client client configured with this resource's base URL
     */
    public ChatPath(ApiClient client) {
        this.client = client;
    }
    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned ApiClient calls to contact Planning Center.
     *
     * @return the {@link ChatService} interface for this path
     */
    public ChatService api() { return client.create(ChatService.class); }
}
