package org.quelea.planningcenter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.quelea.planningcenter.jsonapi.ResourceConverter;
import org.quelea.planningcenter.http.ApiClient;
import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.ApiRequestBody;
import org.quelea.planningcenter.http.ApiResponseBody;
import org.quelea.planningcenter.http.ApiUrl;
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
import org.quelea.planningcenter.util.ApiClientUtil;
import java.io.IOException;
import java.time.Duration;

import static com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;

/**
 * Entry point for authenticated Planning Center requests.
 *
 * <p>Use an {@link AuthToken} for OAuth or {@link #withPersonalAccessToken(String, String)}
 * for a personal access token. Navigate Services resources using {@link #services()},
 * then call {@code api()} on a path to obtain a service. Service methods
 * return calls that do not perform network I/O until executed or enqueued.
 * Inspect the response's status before using its body.</p>
 *
 * <p>The typed Services, Current and Webhooks APIs have separate resource registries.
 * {@link #request(String, String, ApiRequestBody)} provides raw access to
 * other endpoints. A client sends credentials with its requests; keep tokens and
 * secrets out of logs and source control.</p>
 */
public class PlanningCenterClient {

    private static final Duration DEFAULT_REQUEST_TIMEOUT = Duration.ofSeconds(30);
    private final ApiClient client;

    /**
     * Creates a client using an OAuth token that can refresh as needed. API
     * HTTP exchanges time out after 30 seconds by default.
     * @param authToken OAuth credentials and refresh-token state
     */
    public PlanningCenterClient(AuthToken authToken) {
        this(authToken, DEFAULT_REQUEST_TIMEOUT);
    }

    /**
     * Creates an OAuth client with a timeout for each API HTTP exchange.
     * The timeout includes the response body. OAuth token exchanges have their
     * own timeout; this setting does not limit token refresh or retry delays.
     *
     * @param authToken OAuth credentials and refresh-token state
     * @param timeout maximum duration of each API HTTP exchange
     * @throws NullPointerException if timeout is null
     * @throws IllegalArgumentException if timeout is zero or negative
     */
    public PlanningCenterClient(AuthToken authToken, Duration timeout) {
        this(authToken, "https://api.planningcenteronline.com/", timeout);
    }

    PlanningCenterClient(AuthToken authToken, String baseUrl) {
        this(authToken, baseUrl, DEFAULT_REQUEST_TIMEOUT);
    }

    PlanningCenterClient(AuthToken authToken, String baseUrl, Duration timeout) {
        this(() -> "Bearer " + authToken.getCurrentAccessToken().orElse("0"), baseUrl, timeout);
    }

    /**
     * Creates a client authenticated as the owner of a personal access token.
     * API HTTP exchanges time out after 30 seconds by default.
     * @param clientId personal access token application ID
     * @param secret personal access token secret
     * @return an authenticated client
     * @throws NullPointerException if either credential is null
     */
    public static PlanningCenterClient withPersonalAccessToken(String clientId, String secret) {
        return withPersonalAccessToken(clientId, secret, DEFAULT_REQUEST_TIMEOUT);
    }

    /**
     * Creates a personal-access-token client with a timeout for each API HTTP
     * exchange, including the response body. Retry delays are not included.
     *
     * @param clientId personal access token application ID
     * @param secret personal access token secret
     * @param timeout maximum duration of each API HTTP exchange
     * @return an authenticated client
     * @throws NullPointerException if a credential or timeout is null
     * @throws IllegalArgumentException if timeout is zero or negative
     */
    public static PlanningCenterClient withPersonalAccessToken(String clientId, String secret, Duration timeout) {
        return withPersonalAccessToken(clientId, secret, "https://api.planningcenteronline.com/", timeout);
    }

    static PlanningCenterClient withPersonalAccessToken(String clientId, String secret, String baseUrl) {
        return withPersonalAccessToken(clientId, secret, baseUrl, DEFAULT_REQUEST_TIMEOUT);
    }

    static PlanningCenterClient withPersonalAccessToken(String clientId, String secret, String baseUrl, Duration timeout) {
        String credentials = java.util.Objects.requireNonNull(clientId, "clientId") + ":"
                + java.util.Objects.requireNonNull(secret, "secret");
        String authorization = "Basic " + java.util.Base64.getEncoder().encodeToString(
                credentials.getBytes(java.nio.charset.StandardCharsets.ISO_8859_1));
        return new PlanningCenterClient(() -> authorization, baseUrl, timeout);
    }

    private PlanningCenterClient(java.util.function.Supplier<String> authorization, String baseUrl, Duration timeout) {
        client = new ApiClient.Builder()
                .baseUrl(baseUrl)
                .authorization(authorization)
                .timeout(timeout)
                .converter(new ResourceConverter(
                        new ObjectMapper()
                                .registerModule(new JavaTimeModule())
                                .configure(FAIL_ON_UNKNOWN_PROPERTIES, false),
                        Organization.class, Song.class, SongSchedule.class, Folder.class, ServiceType.class, TimePreferenceOption.class, Plan.class, LinkedPublishingEpisode.class, PlanNote.class, PlanNoteCategory.class, PlanTemplate.class, PlanImportMetadata.class,
                        Schedule.class, PlanPerson.class, PlanPersonTime.class, Person.class, AttachmentType.class, AttachmentTypeGroup.class, Series.class, Contributor.class, PlanTime.class, ItemTime.class, Team.class, Email.class, LiveController.class, Live.class, Zoom.class, PublicView.class, Attendance.class, SplitTeamRehearsalAssignment.class, SchedulingPreference.class, ItemAssignment.class, NeededPosition.class, TeamLeader.class, AvailableSignup.class, SignupSheet.class, SignupSheetMetadata.class, ScheduledPerson.class, Chat.class, Blockout.class, BlockoutDate.class, BlockoutException.class, EmailTemplate.class, ReportTemplate.class, TextSetting.class, TeamPosition.class, PersonTeamPositionAssignment.class, Item.class, ItemNote.class, ItemNoteCategory.class,
                        SkippedAttachment.class, Arrangement.class, ArrangementSections.class, MediaSchedule.class, Tag.class, TagGroup.class, Key.class, Layout.class, Attachment.class, Media.class, CustomSlide.class, AttachmentActivity.class))
                .build();
    }

    /**
     * Creates an authenticated raw request to the configured API origin.
     * The caller owns the response and must close it after execution.
     * @param method HTTP method
     * @param path relative API path, for example {@code people/v2/people}
     * @param body request body, or null when allowed by the HTTP method
     * @return a call that has not yet been executed
     * @throws IllegalArgumentException if the resolved URL is outside the API origin
     */
    public ApiCall<ApiResponseBody> request(String method, String path, ApiRequestBody body) {
        ApiUrl base = client.baseUrl();
        ApiUrl target = base.resolve(java.util.Objects.requireNonNull(path, "path"));
        if (target == null || !target.scheme().equals(base.scheme()) || !target.host().equals(base.host())
                || target.port() != base.port() || target.username().length() != 0 || target.password().length() != 0) {
            throw new IllegalArgumentException("Request must use the configured API origin");
        }
        return client.rawCall(method, target, body);
    }

    /**
     * Creates a multipart upload request to Planning Center's file-upload service.
     * The raw JSON:API response contains the uploaded file UUID; close the response
     * after reading it. Use {@link ApiRequestBody#fromFile(java.nio.file.Path,
     * org.quelea.planningcenter.http.ApiMediaType)} to stream a file from disk.
     * @param filename filename sent with the file part
     * @param file file contents and media type
     * @return a call that has not yet been executed
     */
    public ApiCall<ApiResponseBody> uploadFile(String filename, ApiRequestBody file) {
        return uploadFile(filename, file, ApiUrl.get("https://upload.planningcenteronline.com/v2/files"));
    }

    ApiCall<ApiResponseBody> uploadFile(String filename, ApiRequestBody file, ApiUrl uploadUrl) {
        return client.rawCall("POST", uploadUrl, ApiRequestBody.multipartFile(filename, file));
    }

    /**
     * Synchronously checks whether the Services organization request succeeds.
     * @return false for an unsuccessful response or an I/O failure
     */
    public boolean isConnected() {
        try {
            return services().api().get().execute().isSuccessful();
        } catch (IOException ex) {
            return false;
        }
    }

    /**
     * Returns the Current API service, using its own JSON:API type registry.
     * @return Current API operations
     */
    public org.quelea.planningcenter.service.current.CurrentService current() {
        ApiClient current = client.newBuilder()
                .baseUrl(client.baseUrl().resolve("current/v2/"))
                .converter(new ResourceConverter(
                        new ObjectMapper().registerModule(new JavaTimeModule()).configure(FAIL_ON_UNKNOWN_PROPERTIES, false),
                        org.quelea.planningcenter.model.current.CurrentPerson.class,
                        org.quelea.planningcenter.model.current.CurrentOrganization.class))
                .build();
        return current.create(org.quelea.planningcenter.service.current.CurrentService.class);
    }

    /**
     * Returns the Webhooks API service, using its own JSON:API type registry.
     * @return Webhooks API operations
     */
    public org.quelea.planningcenter.service.webhooks.WebhooksService webhooks() {
        ApiClient webhooks = client.newBuilder()
                .baseUrl(client.baseUrl().resolve("webhooks/v2/"))
                .converter(new ResourceConverter(
                        new ObjectMapper().registerModule(new JavaTimeModule()).configure(FAIL_ON_UNKNOWN_PROPERTIES, false),
                        org.quelea.planningcenter.model.webhooks.WebhookOrganization.class,
                        org.quelea.planningcenter.model.webhooks.AvailableEvent.class,
                        org.quelea.planningcenter.model.webhooks.WebhookSubscription.class,
                        org.quelea.planningcenter.model.webhooks.WebhookEvent.class,
                        org.quelea.planningcenter.model.webhooks.WebhookDelivery.class))
                .build();
        return webhooks.create(org.quelea.planningcenter.service.webhooks.WebhooksService.class);
    }

    /**
     * Starts navigation at the Services organization.
     * @return Services organization path
     */
    public OrganizationPath services() {
        return new OrganizationPath(ApiClientUtil.appendPath(client, "services/v2/"));
    }

}
