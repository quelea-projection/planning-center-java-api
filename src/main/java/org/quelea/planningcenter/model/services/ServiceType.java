package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;
import java.util.List;

/**
 * A container for plans and teams of a particular kind of service.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/service_type">Services ServiceType reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ServiceType")
public class ServiceType extends BaseModel implements Attachable {

    /** Creates an empty ServiceType instance. */
    public ServiceType() { }

    /** Time the service type was archived, if applicable.
     * @return the current value
     * @param archivedAt the value to set
     */
    @JsonProperty("archived_at")
    private Instant archivedAt;
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** When the resource was deleted, if provided.
     * @return the current value
     * @param deletedAt the value to set
     */
    @JsonProperty("deleted_at")
    private Instant deletedAt;
    /** Display name of the service type.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** Display order of the service type.
     * @return the current value
     * @param sequence the value to set
     */
    private int sequence;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    /** Whether attachment types are enabled.
     * @return the current value
     * @param attachmentTypesEnabled the value to set
     */
    @JsonProperty("attachment_types_enabled")
    private boolean attachmentTypesEnabled;
    /** The background check permissions setting.
     * @return the current value
     * @param backgroundCheckPermissions the value to set
     */
    @JsonProperty("background_check_permissions")
    private String backgroundCheckPermissions;
    /** The comment permissions setting.
     * @return the current value
     * @param commentPermissions the value to set
     */
    @JsonProperty("comment_permissions")
    private String commentPermissions;
    /** The frequency setting.
     * @return the current value
     * @param frequency the value to set
     */
    private String frequency;
    /** The API’s last-plan-from setting.
     * @return the current value
     * @param lastPlanFrom the value to set
     */
    @JsonProperty("last_plan_from")
    private String lastPlanFrom;
    /** Permissions associated with the current user and service type.
     * @return the current value
     * @param permissions the value to set
     */
    private String permissions;
    /** Custom item type data returned by the API.
     * @return the current value
     * @param customItemTypes the value to set
     */
    @JsonProperty("custom_item_types") private List<com.fasterxml.jackson.databind.JsonNode> customItemTypes;
    /** Standard item type data returned by the API.
     * @return the current value
     * @param standardItemTypes the value to set
     */
    @JsonProperty("standard_item_types") private List<com.fasterxml.jackson.databind.JsonNode> standardItemTypes;
    /** Whether scheduled publishing is enabled.
     * @return the current value
     * @param scheduledPublish the value to set
     */
    @JsonProperty("scheduled_publish") private Boolean scheduledPublish;

    /** Folder containing the service type, when supplied in the response.
     * @return the current value
     * @param parent the value to set
     */
    @Relationship("parent")
    private Folder parent;
    /** Time preference options associated with the service type, when supplied in the response.
     * @return the current value
     * @param timePreferenceOptions the value to set
     */
    @Relationship("time_preference_options")
    private List<TimePreferenceOption> timePreferenceOptions;
}
