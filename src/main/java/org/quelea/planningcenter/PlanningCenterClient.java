package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.jasminb.jsonapi.retrofit.JSONAPIConverterFactory;
import okhttp3.OkHttpClient;
import org.quelea.planningcenter.auth.AuthToken;
import org.quelea.planningcenter.model.services.Arrangement;
import org.quelea.planningcenter.model.services.ArrangementSections;
import org.quelea.planningcenter.model.services.Attachment;
import org.quelea.planningcenter.model.services.SkippedAttachment;
import org.quelea.planningcenter.model.services.Zoom;
import org.quelea.planningcenter.model.services.Attendance;
import org.quelea.planningcenter.model.services.PublicView;
import org.quelea.planningcenter.model.services.AttachmentActivity;
import org.quelea.planningcenter.model.services.AttachmentType;
import org.quelea.planningcenter.model.services.AttachmentTypeGroup;
import org.quelea.planningcenter.model.services.Contributor;
import org.quelea.planningcenter.model.services.CustomSlide;
import org.quelea.planningcenter.model.services.Folder;
import org.quelea.planningcenter.model.services.Live;
import org.quelea.planningcenter.model.services.LiveController;
import org.quelea.planningcenter.model.services.Item;
import org.quelea.planningcenter.model.services.ItemAssignment;
import org.quelea.planningcenter.model.services.ItemNote;
import org.quelea.planningcenter.model.services.ItemNoteCategory;
import org.quelea.planningcenter.model.services.ItemTime;
import org.quelea.planningcenter.model.services.Key;
import org.quelea.planningcenter.model.services.Layout;
import org.quelea.planningcenter.model.services.Media;
import org.quelea.planningcenter.model.services.MediaSchedule;
import org.quelea.planningcenter.model.services.Organization;
import org.quelea.planningcenter.model.services.Person;
import org.quelea.planningcenter.model.services.PersonTeamPositionAssignment;
import org.quelea.planningcenter.model.services.Plan;
import org.quelea.planningcenter.model.services.LinkedPublishingEpisode;
import org.quelea.planningcenter.model.services.PlanImportMetadata;
import org.quelea.planningcenter.model.services.PlanNote;
import org.quelea.planningcenter.model.services.PlanNoteCategory;
import org.quelea.planningcenter.model.services.PlanPerson;
import org.quelea.planningcenter.model.services.PlanPersonTime;
import org.quelea.planningcenter.model.services.PlanTime;
import org.quelea.planningcenter.model.services.PlanTemplate;
import org.quelea.planningcenter.model.services.Schedule;
import org.quelea.planningcenter.model.services.Series;
import org.quelea.planningcenter.model.services.ServiceType;
import org.quelea.planningcenter.model.services.Song;
import org.quelea.planningcenter.model.services.SongSchedule;
import org.quelea.planningcenter.model.services.Chat;
import org.quelea.planningcenter.model.services.AvailableSignup;
import org.quelea.planningcenter.model.services.SignupSheet;
import org.quelea.planningcenter.model.services.SignupSheetMetadata;
import org.quelea.planningcenter.model.services.ScheduledPerson;
import org.quelea.planningcenter.model.services.Blockout;
import org.quelea.planningcenter.model.services.BlockoutException;
import org.quelea.planningcenter.model.services.BlockoutDate;
import org.quelea.planningcenter.model.services.ReportTemplate;
import org.quelea.planningcenter.model.services.EmailTemplate;
import org.quelea.planningcenter.model.services.Email;
import org.quelea.planningcenter.model.services.Team;
import org.quelea.planningcenter.model.services.TeamLeader;
import org.quelea.planningcenter.model.services.SchedulingPreference;
import org.quelea.planningcenter.model.services.SplitTeamRehearsalAssignment;
import org.quelea.planningcenter.model.services.NeededPosition;
import org.quelea.planningcenter.model.services.TextSetting;
import org.quelea.planningcenter.model.services.TeamPosition;
import org.quelea.planningcenter.model.services.Tag;
import org.quelea.planningcenter.model.services.TagGroup;
import org.quelea.planningcenter.model.services.TimePreferenceOption;
import org.quelea.planningcenter.path.services.OrganizationPath;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
import java.io.IOException;

import static com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;

public class PlanningCenterClient {

    private final Retrofit retrofit;

    public PlanningCenterClient(AuthToken authToken) {
        this(authToken, "https://api.planningcenteronline.com/");
    }

    PlanningCenterClient(AuthToken authToken, String baseUrl) {
        this(() -> "Bearer " + authToken.getCurrentAccessToken().orElse("0"), baseUrl);
    }

    /** Creates a client authenticated as the owner of a personal access token. */
    public static PlanningCenterClient withPersonalAccessToken(String clientId, String secret) {
        return withPersonalAccessToken(clientId, secret, "https://api.planningcenteronline.com/");
    }

    static PlanningCenterClient withPersonalAccessToken(String clientId, String secret, String baseUrl) {
        String authorization = okhttp3.Credentials.basic(
                java.util.Objects.requireNonNull(clientId, "clientId"),
                java.util.Objects.requireNonNull(secret, "secret"));
        return new PlanningCenterClient(() -> authorization, baseUrl);
    }

    private PlanningCenterClient(java.util.function.Supplier<String> authorization, String baseUrl) {
        retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(new OkHttpClient.Builder()
                        .addInterceptor(chain ->
                                chain.proceed(chain.request().newBuilder()
                                        .header("Authorization", authorization.get())
                                        .build())
                        )
                        .build())
                .addConverterFactory(new JSONAPIConverterFactory(
                        new ObjectMapper()
                                .registerModule(new JavaTimeModule())
                                .configure(FAIL_ON_UNKNOWN_PROPERTIES, false),
                        Organization.class, Song.class, SongSchedule.class, Folder.class, ServiceType.class, TimePreferenceOption.class, Plan.class, LinkedPublishingEpisode.class, PlanNote.class, PlanNoteCategory.class, PlanTemplate.class, PlanImportMetadata.class,
                        Schedule.class, PlanPerson.class, PlanPersonTime.class, Person.class, AttachmentType.class, AttachmentTypeGroup.class, Series.class, Contributor.class, PlanTime.class, ItemTime.class, Team.class, Email.class, LiveController.class, Live.class, Zoom.class, PublicView.class, Attendance.class, SplitTeamRehearsalAssignment.class, SchedulingPreference.class, ItemAssignment.class, NeededPosition.class, TeamLeader.class, AvailableSignup.class, SignupSheet.class, SignupSheetMetadata.class, ScheduledPerson.class, Chat.class, Blockout.class, BlockoutDate.class, BlockoutException.class, EmailTemplate.class, ReportTemplate.class, TextSetting.class, TeamPosition.class, PersonTeamPositionAssignment.class, Item.class, ItemNote.class, ItemNoteCategory.class,
                        SkippedAttachment.class, Arrangement.class, ArrangementSections.class, MediaSchedule.class, Tag.class, TagGroup.class, Key.class, Layout.class, Attachment.class, Media.class, CustomSlide.class, AttachmentActivity.class))
                .build();
    }

    /** Creates an authenticated request to a relative Planning Center API path. */
    public okhttp3.Call request(String method, String path, okhttp3.RequestBody body) {
        okhttp3.HttpUrl base = retrofit.baseUrl();
        okhttp3.HttpUrl target = base.resolve(java.util.Objects.requireNonNull(path, "path"));
        if (target == null || !target.scheme().equals(base.scheme()) || !target.host().equals(base.host())
                || target.port() != base.port() || target.username().length() != 0 || target.password().length() != 0) {
            throw new IllegalArgumentException("Request must use the configured API origin");
        }
        okhttp3.Request request = new okhttp3.Request.Builder().url(target)
                .method(method, body).build();
        return retrofit.callFactory().newCall(request);
    }

    /** Uploads a file and returns the raw JSON:API response containing its file UUID. */
    public okhttp3.Call uploadFile(String filename, okhttp3.RequestBody file) {
        return uploadFile(filename, file, okhttp3.HttpUrl.get("https://upload.planningcenteronline.com/v2/files"));
    }

    okhttp3.Call uploadFile(String filename, okhttp3.RequestBody file, okhttp3.HttpUrl uploadUrl) {
        okhttp3.RequestBody multipart = new okhttp3.MultipartBody.Builder()
                .setType(okhttp3.MultipartBody.FORM)
                .addFormDataPart("file", java.util.Objects.requireNonNull(filename, "filename"),
                        java.util.Objects.requireNonNull(file, "file"))
                .build();
        okhttp3.Request request = new okhttp3.Request.Builder().url(uploadUrl).post(multipart).build();
        return retrofit.callFactory().newCall(request);
    }

    public boolean isConnected() {
        try {
            return services().api().get().execute().isSuccessful();
        } catch (IOException ex) {
            return false;
        }
    }

    /** Current API resources use their own JSON:API type registry. */
    public org.quelea.planningcenter.service.current.CurrentService current() {
        Retrofit current = new Retrofit.Builder()
                .baseUrl(retrofit.baseUrl().resolve("current/v2/"))
                .callFactory(retrofit.callFactory())
                .addConverterFactory(new JSONAPIConverterFactory(
                        new ObjectMapper().registerModule(new JavaTimeModule()).configure(FAIL_ON_UNKNOWN_PROPERTIES, false),
                        org.quelea.planningcenter.model.current.CurrentPerson.class,
                        org.quelea.planningcenter.model.current.CurrentOrganization.class))
                .build();
        return current.create(org.quelea.planningcenter.service.current.CurrentService.class);
    }

    /** Webhooks API resources have their own JSON:API type registry. */
    public org.quelea.planningcenter.service.webhooks.WebhooksService webhooks() {
        Retrofit webhooks = new Retrofit.Builder()
                .baseUrl(retrofit.baseUrl().resolve("webhooks/v2/"))
                .callFactory(retrofit.callFactory())
                .addConverterFactory(new JSONAPIConverterFactory(
                        new ObjectMapper().registerModule(new JavaTimeModule()).configure(FAIL_ON_UNKNOWN_PROPERTIES, false),
                        org.quelea.planningcenter.model.webhooks.WebhookOrganization.class,
                        org.quelea.planningcenter.model.webhooks.AvailableEvent.class,
                        org.quelea.planningcenter.model.webhooks.WebhookSubscription.class,
                        org.quelea.planningcenter.model.webhooks.WebhookEvent.class,
                        org.quelea.planningcenter.model.webhooks.WebhookDelivery.class))
                .build();
        return webhooks.create(org.quelea.planningcenter.service.webhooks.WebhooksService.class);
    }

    public OrganizationPath services() {
        return new OrganizationPath(RetrofitUtil.appendPath(retrofit, "services/v2/"));
    }

}
