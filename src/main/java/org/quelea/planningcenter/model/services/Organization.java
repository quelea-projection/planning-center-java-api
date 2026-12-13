package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * The organization represented by the Services API.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/organization">Services Organization reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Organization")
public class Organization extends BaseModel {

    /** Creates an empty Organization instance. */
    public Organization() { }
    /** Whether MP3 downloads are allowed.
     * @return the current value
     * @param allowMp3Download the value to set
     */
    @JsonProperty("allow_mp3_download") private Boolean allowMp3Download;
    /** Whether the organization’s calendar starts on Sunday.
     * @return the current value
     * @param calendarStartsOnSunday the value to set
     */
    @JsonProperty("calendar_starts_on_sunday") private Boolean calendarStartsOnSunday;
    /** Whether CCLI automatic reporting is enabled.
     * @return the current value
     * @param ccliAutoReportingEnabled the value to set
     */
    @JsonProperty("ccli_auto_reporting_enabled") private Boolean ccliAutoReportingEnabled;
    /** Whether additional file storage is allowed.
     * @return the current value
     * @param extraFileStorageAllowed the value to set
     */
    @JsonProperty("extra_file_storage_allowed") private Boolean extraFileStorageAllowed;
    /** The additional file storage charges reported by the API.
     * @return the current value
     * @param fileStorageExtraCharges the value to set
     */
    @JsonProperty("file_storage_extra_charges") private Integer fileStorageExtraCharges;
    /** Whether a RehearsalPack connection is configured.
     * @return the current value
     * @param rehearsalPackConnected the value to set
     */
    @JsonProperty("rehearsal_pack_connected") private Boolean rehearsalPackConnected;
    /** Whether a download permission must be set.
     * @return the current value
     * @param requiredToSetDownloadPermission the value to set
     */
    @JsonProperty("required_to_set_download_permission") private String requiredToSetDownloadPermission;


    /** The organization’s CCLI information.
     * @return the current value
     * @param ccli the value to set
     */
    private String ccli;
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** The date format setting.
     * @return the current value
     * @param dateFormat the value to set
     */
    @JsonProperty("date_format")
    private String dateFormat;
    /** Whether Music Stand is enabled.
     * @return the current value
     * @param musicStandEnabled the value to set
     */
    @JsonProperty("music_stand_enabled")
    private boolean musicStandEnabled;
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** Whether Projector is enabled.
     * @return the current value
     * @param projectorEnabled the value to set
     */
    @JsonProperty("projector_enabled")
    private boolean projectorEnabled;
    /** The time zone identifier.
     * @return the current value
     * @param timeZone the value to set
     */
    @JsonProperty("time_zone")
    private String timeZone;
    /** Whether 24-hour time is enabled.
     * @return the current value
     * @param twentyFourHourTime the value to set
     */
    @JsonProperty("twenty_four_hour_time")
    private boolean twentyFourHourTime;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    /** The organization owner’s display name.
     * @return the current value
     * @param ownerName the value to set
     */
    @JsonProperty("owner_name")
    private String ownerName;
    /** The organization secret; handle it as a credential.
     * @return the current value
     * @param secret the value to set
     */
    private String secret;
    /** Whether CCLI is connected.
     * @return the current value
     * @param ccliConnected the value to set
     */
    @JsonProperty("ccli_connected")
    private boolean ccliConnected;
    /** Whether CCLI reporting is enabled.
     * @return the current value
     * @param ccliReportingEnabled the value to set
     */
    @JsonProperty("ccli_reporting_enabled")
    private boolean ccliReportingEnabled;
    /** Whether the file storage allowance has been exceeded.
     * @return the current value
     * @param fileStorageExceeded the value to set
     */
    @JsonProperty("file_storage_exceeded")
    private boolean fileStorageExceeded;
    /** The file storage allowance.
     * @return the current value
     * @param fileStorageSize the value to set
     */
    @JsonProperty("file_storage_size")
    private boolean fileStorageSize;
    /** The amount of file storage used.
     * @return the current value
     * @param fileStorageSizeUsed the value to set
     */
    @JsonProperty("file_storage_size_used")
    private boolean fileStorageSizeUsed;
    /** Whether extra file storage is enabled.
     * @return the current value
     * @param fileStorageExtraEnabled the value to set
     */
    @JsonProperty("file_storage_extra_enabled")
    private boolean fileStorageExtraEnabled;
    /** Whether RehearsalMix is enabled.
     * @return the current value
     * @param rehearsalMixEnabled the value to set
     */
    @JsonProperty("rehearsal_mix_enabled")
    private boolean rehearsalMixEnabled;
    /** The legacy API identifier.
     * @return the current value
     * @param legacyId the value to set
     */
    @JsonProperty("legacy_id")
    private String legacyId;
    /** The number of people allowed.
     * @return the current value
     * @param peopleAllowed the value to set
     */
    @JsonProperty("people_allowed")
    private int peopleAllowed;
    /** The number of people remaining.
     * @return the current value
     * @param peopleRemaining the value to set
     */
    @JsonProperty("people_remaining")
    private int peopleRemaining;
    /** The beta setting returned by the API.
     * @return the current value
     * @param beta the value to set
     */
    private boolean beta;
}
