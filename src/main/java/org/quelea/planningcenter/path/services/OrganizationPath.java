package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.OrganizationService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;

@AllArgsConstructor
public class OrganizationPath {

    private final Retrofit retrofit;

    public TagGroupsPath tagGroups() { return new TagGroupsPath(RetrofitUtil.appendPath(retrofit, "tag_groups/")); }
    public TagGroupPath tagGroup(String id) { return new TagGroupPath(RetrofitUtil.appendPath(retrofit, "tag_groups/" + id + "/")); }
    /** OpenAPI uses the singular chat path. */
    public ChatsPath chat() { return new ChatsPath(RetrofitUtil.appendPath(retrofit, "chat/")); }
    public ChatPath chat(String id) { return new ChatPath(RetrofitUtil.appendPath(retrofit, "chat/" + id + "/")); }
    /** The vertex reference separately documents the plural chats path. */
    public ChatsPath chats() { return new ChatsPath(RetrofitUtil.appendPath(retrofit, "chats/")); }
    public ChatPath chats(String id) { return new ChatPath(RetrofitUtil.appendPath(retrofit, "chats/" + id + "/")); }
    public EmailTemplatesPath emailTemplates() { return new EmailTemplatesPath(RetrofitUtil.appendPath(retrofit, "email_templates/")); }
    public EmailTemplatePath emailTemplate(String id) { return new EmailTemplatePath(RetrofitUtil.appendPath(retrofit, "email_templates/" + id + "/")); }
    public ReportTemplatesPath reportTemplates() { return new ReportTemplatesPath(RetrofitUtil.appendPath(retrofit, "report_templates/")); }
    public ReportTemplatePath reportTemplate(String id) { return new ReportTemplatePath(RetrofitUtil.appendPath(retrofit, "report_templates/" + id + "/")); }
    public SeriesCollectionPath series() { return new SeriesCollectionPath(RetrofitUtil.appendPath(retrofit, "series/")); }
    public SeriesPath series(String id) { return new SeriesPath(RetrofitUtil.appendPath(retrofit, "series/" + id + "/")); }
    public AttachmentTypesPath attachmentTypes() { return new AttachmentTypesPath(RetrofitUtil.appendPath(retrofit, "attachment_types/")); }
    public AttachmentTypePath attachmentType(String id) { return new AttachmentTypePath(RetrofitUtil.appendPath(retrofit, "attachment_types/" + id + "/")); }
    public TeamsPath teams() { return new TeamsPath(RetrofitUtil.appendPath(retrofit, "teams/")); }
    public TeamPath team(String id) { return new TeamPath(RetrofitUtil.appendPath(retrofit, "teams/" + id + "/")); }
    public SongsPath songs() {
        return new SongsPath(RetrofitUtil.appendPath(retrofit, "songs/"));
    }

    public SongPath song(String id) { return new SongPath(RetrofitUtil.appendPath(retrofit, "songs/" + id + "/")); }

    /** The Services person associated with the current credentials. */
    public PersonPath me() { return new PersonPath(RetrofitUtil.appendPath(retrofit, "me/")); }
    public PersonPath person(String id) { return new PersonPath(RetrofitUtil.appendPath(retrofit, "people/" + id + "/")); }
    public PeoplePath people() {
        return new PeoplePath(RetrofitUtil.appendPath(retrofit, "people/"));
    }

    public FoldersPath folders() {
        return new FoldersPath(RetrofitUtil.appendPath(retrofit, "folders/"));
    }

    public FolderPath folder(String id) {
        return new FolderPath(RetrofitUtil.appendPath(retrofit, "folders/" + id + "/"));
    }

    public MediasPath media() {
        return new MediasPath(RetrofitUtil.appendPath(retrofit, "media/"));
    }

    public MediaPath media(String id) {
        return new MediaPath(RetrofitUtil.appendPath(retrofit, "media/" + id + "/"));
    }

    public ServiceTypesPath serviceTypes() {
        return new ServiceTypesPath(RetrofitUtil.appendPath(retrofit, "service_types/"));
    }

    public ServiceTypePath serviceType(String id) {
        return new ServiceTypePath(RetrofitUtil.appendPath(retrofit, "service_types/" + id + "/"));
    }

    public OrganizationService api() {
        return retrofit.create(OrganizationService.class);
    }
}
