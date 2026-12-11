package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("Person")
public class Person extends BaseModel implements ItemAssignable {

    @JsonProperty("created_at")
    private Instant createdAt;
    @JsonProperty("first_name")
    private String firstName;
    @JsonProperty("last_name")
    private String lastName;
    @JsonProperty("name_prefix")
    private String namePrefix;
    @JsonProperty("name_suffix")
    private String nameSuffix;
    @JsonProperty("updated_at")
    private Instant updatedAt;
    private java.time.LocalDate anniversary;
    private java.time.LocalDate birthdate;
    @JsonProperty("given_name")
    private String givenName;
    @JsonProperty("middle_name")
    private String middleName;
    private String nickname;
    @JsonProperty("photo_url")
    private String photoUrl;
    @JsonProperty("photo_thumbnail_url")
    private String photoThumbnailUrl;
    @JsonProperty("full_name")
    private String fullName;
    private String permissions;
    private String status;
    @JsonProperty("ical_code")
    private String icalCode;
    @JsonProperty("logged_in_at")
    private Instant loggedInAt;
    private String notes;
    @JsonProperty("passed_background_check")
    private boolean passedBackgroundCheck;
    @JsonProperty("site_administrator")
    private boolean siteAdministrator;
    @JsonProperty("praise_charts_enabled")
    private boolean praiseChartsEnabled;
    @JsonProperty("max_permissions")
    private String maxPermissions;
    @JsonProperty("me_tab")
    private String meTab;
    @JsonProperty("plans_tab")
    private String plansTab;
    @JsonProperty("songs_tab")
    private String songsTab;
    @JsonProperty("media_tab")
    private String mediaTab;
    @JsonProperty("people_tab")
    private String peopleTab;

    @JsonProperty("access_media_attachments") private Boolean accessMediaAttachments;
    @JsonProperty("access_plan_attachments") private Boolean accessPlanAttachments;
    @JsonProperty("access_song_attachments") private Boolean accessSongAttachments;
    @JsonProperty("archived") private Boolean archived;
    @JsonProperty("archived_at") private Instant archivedAt;
    @JsonProperty("assigned_to_rehearsal_team") private Boolean assignedToRehearsalTeam;
    @JsonProperty("can_edit_all_people") private Boolean canEditAllPeople;
    @JsonProperty("can_search") private Boolean canSearch;
    @JsonProperty("can_view_all_people") private Boolean canViewAllPeople;
    @JsonProperty("facebook_id") private String facebookId;
    @JsonProperty("legacy_id") private String legacyId;
    @JsonProperty("max_permissions_v2") private String maxPermissionsV2;
    @JsonProperty("max_plan_permissions") private String maxPlanPermissions;
    @JsonProperty("media_permissions") private String mediaPermissions;
    @JsonProperty("onboardings") private java.util.List<com.fasterxml.jackson.databind.JsonNode> onboardings;
    @JsonProperty("person_permissions") private String personPermissions;
    @JsonProperty("plan_permissions") private String planPermissions;
    @JsonProperty("preferred_app") private String preferredApp;
    @JsonProperty("preferred_max_plans_per_day") private Integer preferredMaxPlansPerDay;
    @JsonProperty("preferred_max_plans_per_month") private Integer preferredMaxPlansPerMonth;
    @JsonProperty("profile_name") private String profileName;
    @JsonProperty("signature") private String signature;
    @JsonProperty("song_permissions") private String songPermissions;

    @Relationship("created_by")
    private Person createdBy;
    @Relationship("updated_by")
    private Person updatedBy;
    @Relationship("current_folder")
    private Folder currentFolder;

}
