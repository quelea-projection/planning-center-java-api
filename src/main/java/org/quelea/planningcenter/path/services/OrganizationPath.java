package org.quelea.planningcenter.path.services;

import org.quelea.planningcenter.service.services.OrganizationService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

/**
 * Entry point for an organization's Services resources.
 *
 * <p>Obtain this path from {@link org.quelea.planningcenter.PlanningCenterClient#services()}.
 * For example, use {@link #serviceTypes()} to list service types or
 * {@link #serviceType(String)} to select one before navigating to its plans.
 * {@link #songs()}, {@link #people()} and {@link #folders()} start other
 * organization-level collections. Call {@link #api()} for the organization
 * itself. Navigation only constructs paths; execute or enqueue a service call
 * to send a request.</p>
 */
public class OrganizationPath {

    private final Retrofit retrofit;

    /**
     * Creates a path representing the supplied Retrofit client's base URL.
     * Applications normally obtain this path from the client or a parent path.
     *
     * @param retrofit client configured with this resource's base URL
     */
    public OrganizationPath(Retrofit retrofit) {
        this.retrofit = retrofit;
    }

    /**
     * Navigates to the tag groups path at {@code tag_groups/} relative to this path.
     *
     * @return the tag groups path scoped to the resulting URL
     */
    public TagGroupsPath tagGroups() { return new TagGroupsPath(RetrofitUtil.appendPath(retrofit, "tag_groups/")); }
    /**
     * Navigates to the tag group path at {@code tag_groups/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the tag group path scoped to the resulting URL
     */
    public TagGroupPath tagGroup(String id) { return new TagGroupPath(RetrofitUtil.appendPath(retrofit, "tag_groups/" + id + "/")); }
    /**
     * Navigates to the chats path at {@code chat/} relative to this path.
     *
     * <p>The Services OpenAPI document lists this singular path, while the
     * resource reference lists {@link #chats() the plural path}. The correct
     * live-server behavior has not been verified.</p>
     *
     * @return the chats path scoped to the resulting URL
     */
    public ChatsPath chat() { return new ChatsPath(RetrofitUtil.appendPath(retrofit, "chat/")); }
    /**
     * Navigates to the chat path at {@code chat/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the chat path scoped to the resulting URL
     */
    public ChatPath chat(String id) { return new ChatPath(RetrofitUtil.appendPath(retrofit, "chat/" + id + "/")); }
    /**
     * Navigates to the chats path at {@code chats/} relative to this path.
     *
     * <p>The Services resource reference lists this plural path, while
     * OpenAPI lists {@link #chat() the singular path}. The correct live-server
     * behavior has not been verified.</p>
     *
     * @return the chats path scoped to the resulting URL
     */
    public ChatsPath chats() { return new ChatsPath(RetrofitUtil.appendPath(retrofit, "chats/")); }
    /**
     * Navigates to the chat path at {@code chats/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the chat path scoped to the resulting URL
     */
    public ChatPath chats(String id) { return new ChatPath(RetrofitUtil.appendPath(retrofit, "chats/" + id + "/")); }
    /**
     * Navigates to the email templates path at {@code email_templates/} relative to this path.
     *
     * @return the email templates path scoped to the resulting URL
     */
    public EmailTemplatesPath emailTemplates() { return new EmailTemplatesPath(RetrofitUtil.appendPath(retrofit, "email_templates/")); }
    /**
     * Navigates to the email template path at {@code email_templates/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the email template path scoped to the resulting URL
     */
    public EmailTemplatePath emailTemplate(String id) { return new EmailTemplatePath(RetrofitUtil.appendPath(retrofit, "email_templates/" + id + "/")); }
    /**
     * Navigates to the report templates path at {@code report_templates/} relative to this path.
     *
     * @return the report templates path scoped to the resulting URL
     */
    public ReportTemplatesPath reportTemplates() { return new ReportTemplatesPath(RetrofitUtil.appendPath(retrofit, "report_templates/")); }
    /**
     * Navigates to the report template path at {@code report_templates/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the report template path scoped to the resulting URL
     */
    public ReportTemplatePath reportTemplate(String id) { return new ReportTemplatePath(RetrofitUtil.appendPath(retrofit, "report_templates/" + id + "/")); }
    /**
     * Navigates to the series collection path at {@code series/} relative to this path.
     *
     * @return the series collection path scoped to the resulting URL
     */
    public SeriesCollectionPath series() { return new SeriesCollectionPath(RetrofitUtil.appendPath(retrofit, "series/")); }
    /**
     * Navigates to the series path at {@code series/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the series path scoped to the resulting URL
     */
    public SeriesPath series(String id) { return new SeriesPath(RetrofitUtil.appendPath(retrofit, "series/" + id + "/")); }
    /**
     * Navigates to the attachment types path at {@code attachment_types/} relative to this path.
     *
     * @return the attachment types path scoped to the resulting URL
     */
    public AttachmentTypesPath attachmentTypes() { return new AttachmentTypesPath(RetrofitUtil.appendPath(retrofit, "attachment_types/")); }
    /**
     * Navigates to the attachment type path at {@code attachment_types/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the attachment type path scoped to the resulting URL
     */
    public AttachmentTypePath attachmentType(String id) { return new AttachmentTypePath(RetrofitUtil.appendPath(retrofit, "attachment_types/" + id + "/")); }
    /**
     * Navigates to the teams path at {@code teams/} relative to this path.
     *
     * @return the teams path scoped to the resulting URL
     */
    public TeamsPath teams() { return new TeamsPath(RetrofitUtil.appendPath(retrofit, "teams/")); }
    /**
     * Navigates to the team path at {@code teams/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the team path scoped to the resulting URL
     */
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "teams/" + id + "/")); }
    /**
     * Navigates to the songs path at {@code songs/} relative to this path.
     *
     * @return the songs path scoped to the resulting URL
     */
    public SongsPath songs() {
        return new SongsPath(RetrofitUtil.appendPath(retrofit, "songs/"));
    }

    /**
     * Navigates to the song path at {@code songs/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the song path scoped to the resulting URL
     */
    public SongPath song(String id) { return new SongPath(RetrofitUtil.appendPath(retrofit, "songs/" + id + "/")); }

    /**
     * Navigates to the person path at {@code me/} relative to this path.
     *
     * <p>The Services person associated with the current credentials.
     *
     * @return the person path scoped to the resulting URL
     */
    public PersonPath me() { return new PersonPath(RetrofitUtil.appendPath(retrofit, "me/")); }
    /**
     * Navigates to the person path at {@code people/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the person path scoped to the resulting URL
     */
    public PersonPath person(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "people/" + id + "/")); }
    /**
     * Navigates to the people path at {@code people/} relative to this path.
     *
     * @return the people path scoped to the resulting URL
     */
    public PeoplePath people() {
        return new PeoplePath(RetrofitUtil.appendPath(retrofit, "people/"));
    }

    /**
     * Navigates to the folders path at {@code folders/} relative to this path.
     *
     * @return the folders path scoped to the resulting URL
     */
    public FoldersPath folders() {
        return new FoldersPath(RetrofitUtil.appendPath(retrofit, "folders/"));
    }

    /**
     * Navigates to the folder path at {@code folders/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the folder path scoped to the resulting URL
     */
    public FolderPath folder(String id) {
        return new FolderPath(RetrofitUtil.appendPath(retrofit, "folders/" + id + "/"));
    }

    /**
     * Navigates to the media collection at {@code media/} relative to this path.
     *
     * @return the media collection path
     */
    public MediasPath media() {
        return new MediasPath(RetrofitUtil.appendPath(retrofit, "media/"));
    }

    /**
     * Navigates to the media path at {@code media/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the media path scoped to the resulting URL
     */
    public MediaPath media(String id) {
        return new MediaPath(RetrofitUtil.appendPath(retrofit, "media/" + id + "/"));
    }

    /**
     * Navigates to the service types path at {@code service_types/} relative to this path.
     *
     * @return the service types path scoped to the resulting URL
     */
    public ServiceTypesPath serviceTypes() {
        return new ServiceTypesPath(RetrofitUtil.appendPath(retrofit, "service_types/"));
    }

    /**
     * Navigates to the service type path at {@code service_types/{id}/} relative to this path.
     *
     * @param id identifier appended directly to the path; it must not contain URL
     *        delimiters or form a dot segment such as {@code ..}
     * @return the service type path scoped to the resulting URL
     */
    public ServiceTypePath serviceType(String id) {
        return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_types/" + id + "/"));
    }

    /**
     * Creates the service interface for requests at this path.
     *
     * <p>Creating the interface does not send a request; execute or enqueue
     * the returned Retrofit calls to contact Planning Center.
     *
     * @return the {@link OrganizationService} interface for this path
     */
    public OrganizationService api() {
        return retrofit.create(OrganizationService.class);
    }
}
