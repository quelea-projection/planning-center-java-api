package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A person as represented in Services, including Services-specific scheduling information.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/person">Services Person reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Person")
public class Person extends BaseModel implements ItemAssignable {

    /** Creates an empty Person instance. */
    public Person() { }

    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** First name as represented in Services.
     * @return the current value
     * @param firstName the value to set
     */
    @JsonProperty("first_name")
    private String firstName;
    /** Last name as represented in Services.
     * @return the current value
     * @param lastName the value to set
     */
    @JsonProperty("last_name")
    private String lastName;
    /** The name prefix.
     * @return the current value
     * @param namePrefix the value to set
     */
    @JsonProperty("name_prefix")
    private String namePrefix;
    /** The name suffix.
     * @return the current value
     * @param nameSuffix the value to set
     */
    @JsonProperty("name_suffix")
    private String nameSuffix;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    /** Anniversary date without a time or time zone.
     * @return the current value
     * @param anniversary the value to set
     */
    private java.time.LocalDate anniversary;
    /** Birth date without a time or time zone.
     * @return the current value
     * @param birthdate the value to set
     */
    private java.time.LocalDate birthdate;
    /** The person’s given name.
     * @return the current value
     * @param givenName the value to set
     */
    @JsonProperty("given_name")
    private String givenName;
    /** The middle name.
     * @return the current value
     * @param middleName the value to set
     */
    @JsonProperty("middle_name")
    private String middleName;
    /** The nickname.
     * @return the current value
     * @param nickname the value to set
     */
    private String nickname;
    /** URL of the person's photo.
     * @return the current value
     * @param photoUrl the value to set
     */
    @JsonProperty("photo_url")
    private String photoUrl;
    /** URL of the person's photo thumbnail.
     * @return the current value
     * @param photoThumbnailUrl the value to set
     */
    @JsonProperty("photo_thumbnail_url")
    private String photoThumbnailUrl;
    /** Full display name as returned by Services.
     * @return the current value
     * @param fullName the value to set
     */
    @JsonProperty("full_name")
    private String fullName;
    /** The permissions value returned by the API.
     * @return the current value
     * @param permissions the value to set
     */
    private String permissions;
    /** The status reported by the API.
     * @return the current value
     * @param status the value to set
     */
    private String status;
    /** Code used for the person's iCalendar feed.
     * @return the current value
     * @param icalCode the value to set
     */
    @JsonProperty("ical_code")
    private String icalCode;
    /** When the person last logged in.
     * @return the current value
     * @param loggedInAt the value to set
     */
    @JsonProperty("logged_in_at")
    private Instant loggedInAt;
    /** Notes associated with the resource.
     * @return the current value
     * @param notes the value to set
     */
    private String notes;
    /** Whether the person has passed a background check.
     * @return the current value
     * @param passedBackgroundCheck the value to set
     */
    @JsonProperty("passed_background_check")
    private boolean passedBackgroundCheck;
    /** Whether the person is a site administrator.
     * @return the current value
     * @param siteAdministrator the value to set
     */
    @JsonProperty("site_administrator")
    private boolean siteAdministrator;
    /** Whether PraiseCharts is enabled.
     * @return the current value
     * @param praiseChartsEnabled the value to set
     */
    @JsonProperty("praise_charts_enabled")
    private boolean praiseChartsEnabled;
    /** The maximum permissions value.
     * @return the current value
     * @param maxPermissions the value to set
     */
    @JsonProperty("max_permissions")
    private String maxPermissions;
    /** The setting for the Me tab.
     * @return the current value
     * @param meTab the value to set
     */
    @JsonProperty("me_tab")
    private String meTab;
    /** The setting for the Plans tab.
     * @return the current value
     * @param plansTab the value to set
     */
    @JsonProperty("plans_tab")
    private String plansTab;
    /** The setting for the Songs tab.
     * @return the current value
     * @param songsTab the value to set
     */
    @JsonProperty("songs_tab")
    private String songsTab;
    /** The setting for the Media tab.
     * @return the current value
     * @param mediaTab the value to set
     */
    @JsonProperty("media_tab")
    private String mediaTab;
    /** The setting for the People tab.
     * @return the current value
     * @param peopleTab the value to set
     */
    @JsonProperty("people_tab")
    private String peopleTab;

    /** Whether the person can access media attachments.
     * @return the current value
     * @param accessMediaAttachments the value to set
     */
    @JsonProperty("access_media_attachments") private Boolean accessMediaAttachments;
    /** Whether the person can access plan attachments.
     * @return the current value
     * @param accessPlanAttachments the value to set
     */
    @JsonProperty("access_plan_attachments") private Boolean accessPlanAttachments;
    /** Whether the person can access song attachments.
     * @return the current value
     * @param accessSongAttachments the value to set
     */
    @JsonProperty("access_song_attachments") private Boolean accessSongAttachments;
    /** Whether the person is archived.
     * @return the current value
     * @param archived the value to set
     */
    @JsonProperty("archived") private Boolean archived;
    /** When the resource was archived, if provided.
     * @return the current value
     * @param archivedAt the value to set
     */
    @JsonProperty("archived_at") private Instant archivedAt;
    /** Whether the person is assigned to a rehearsal team.
     * @return the current value
     * @param assignedToRehearsalTeam the value to set
     */
    @JsonProperty("assigned_to_rehearsal_team") private Boolean assignedToRehearsalTeam;
    /** Whether the person can edit all people.
     * @return the current value
     * @param canEditAllPeople the value to set
     */
    @JsonProperty("can_edit_all_people") private Boolean canEditAllPeople;
    /** Whether the person can search.
     * @return the current value
     * @param canSearch the value to set
     */
    @JsonProperty("can_search") private Boolean canSearch;
    /** Whether the person can view all people.
     * @return the current value
     * @param canViewAllPeople the value to set
     */
    @JsonProperty("can_view_all_people") private Boolean canViewAllPeople;
    /** The Facebook identifier.
     * @return the current value
     * @param facebookId the value to set
     */
    @JsonProperty("facebook_id") private String facebookId;
    /** The legacy API identifier.
     * @return the current value
     * @param legacyId the value to set
     */
    @JsonProperty("legacy_id") private String legacyId;
    /** The version-two maximum permissions value.
     * @return the current value
     * @param maxPermissionsV2 the value to set
     */
    @JsonProperty("max_permissions_v2") private String maxPermissionsV2;
    /** The maximum plan permissions value.
     * @return the current value
     * @param maxPlanPermissions the value to set
     */
    @JsonProperty("max_plan_permissions") private String maxPlanPermissions;
    /** The person’s media access level.
     * @return the current value
     * @param mediaPermissions the value to set
     */
    @JsonProperty("media_permissions") private String mediaPermissions;
    /** Onboarding data returned by the API.
     * @return the current value
     * @param onboardings the value to set
     */
    @JsonProperty("onboardings") private java.util.List<com.fasterxml.jackson.databind.JsonNode> onboardings;
    /** The person-permissions value returned by the API.
     * @return the current value
     * @param personPermissions the value to set
     */
    @JsonProperty("person_permissions") private String personPermissions;
    /** The person’s organization-wide plan permission level.
     * @return the current value
     * @param planPermissions the value to set
     */
    @JsonProperty("plan_permissions") private String planPermissions;
    /** The preferred app.
     * @return the current value
     * @param preferredApp the value to set
     */
    @JsonProperty("preferred_app") private String preferredApp;
    /** The preferred maximum number of plans per day.
     * @return the current value
     * @param preferredMaxPlansPerDay the value to set
     */
    @JsonProperty("preferred_max_plans_per_day") private Integer preferredMaxPlansPerDay;
    /** The preferred maximum number of plans per month.
     * @return the current value
     * @param preferredMaxPlansPerMonth the value to set
     */
    @JsonProperty("preferred_max_plans_per_month") private Integer preferredMaxPlansPerMonth;
    /** The profile display name.
     * @return the current value
     * @param profileName the value to set
     */
    @JsonProperty("profile_name") private String profileName;
    /** The person’s signature.
     * @return the current value
     * @param signature the value to set
     */
    @JsonProperty("signature") private String signature;
    /** The song permissions value.
     * @return the current value
     * @param songPermissions the value to set
     */
    @JsonProperty("song_permissions") private String songPermissions;

    /** Person who created this resource, when supplied in the response.
     * @return the current value
     * @param createdBy the value to set
     */
    @Relationship("created_by")
    private Person createdBy;
    /** Person who last updated this resource, when supplied in the response.
     * @return the current value
     * @param updatedBy the value to set
     */
    @Relationship("updated_by")
    private Person updatedBy;
    /** Person's current folder, when supplied in the response.
     * @return the current value
     * @param currentFolder the value to set
     */
    @Relationship("current_folder")
    private Folder currentFolder;

}
