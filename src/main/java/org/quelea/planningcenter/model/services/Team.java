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
 * A Services team, its settings and related resources.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/team">Services Team reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Team")
public class Team extends BaseModel {

    /** Creates an empty Team instance. */
    public Team() { }

    /** Temporary sparse fields; Planning Center discourages third-party use.
     * @return the current value
     * @param canAutoschedule the value to set
     */
    @JsonProperty("can_autoschedule") private Boolean canAutoschedule;
    /** Temporary sparse field; Planning Center discourages third-party use.
     * @return the current value
     * @param canCreatePositions the value to set
     */
    @JsonProperty("can_create_positions") private Boolean canCreatePositions;
    /** Temporary sparse field; Planning Center discourages third-party use.
     * @return the current value
     * @param canEditMembers the value to set
     */
    @JsonProperty("can_edit_members") private Boolean canEditMembers;
    /** Temporary sparse field; Planning Center discourages third-party use.
     * @return the current value
     * @param canViewSettings the value to set
     */
    @JsonProperty("can_view_settings") private Boolean canViewSettings;
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** The sequence used for ordering.
     * @return the current value
     * @param sequence the value to set
     */
    private int sequence;
    /** Scheduling mode: {@code plan}, or {@code time} for a split team.
     * @return the current value
     * @param scheduleTo the value to set
     */
    @JsonProperty("schedule_to")
    private String scheduleTo;
    /** The default scheduling status.
     * @return the current value
     * @param defaultStatus the value to set
     */
    @JsonProperty("default_status")
    private String defaultStatus;
    /** Whether notifications are prepared by default.
     * @return the current value
     * @param defaultPrepareNotifications the value to set
     */
    @JsonProperty("default_prepare_notifications")
    private boolean defaultPrepareNotifications;
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    /** When the resource was archived, if provided.
     * @return the current value
     * @param archivedAt the value to set
     */
    @JsonProperty("archived_at")
    private Instant archivedAt;
    /** Whether scheduling is assigned directly.
     * @return the current value
     * @param assignedDirectly the value to set
     */
    @JsonProperty("assigned_directly")
    private boolean assignedDirectly;
    /** When the resource was deleted, if provided.
     * @return the current value
     * @param deletedAt the value to set
     */
    @JsonProperty("deleted_at")
    private Instant deletedAt;
    /** Whether direct messages are enabled for this team.
     * @return the current value
     * @param directMessagesEnabled the value to set
     */
    @JsonProperty("direct_messages_enabled")
    private Boolean directMessagesEnabled;
    /** Whether this is a rehearsal team.
     * @return the current value
     * @param rehearsalTeam the value to set
     */
    @JsonProperty("rehearsal_team")
    private Boolean rehearsalTeam;
    /** Whether this is a secure team.
     * @return the current value
     * @param secureTeam the value to set
     */
    @JsonProperty("secure_team")
    private Boolean secureTeam;
    /** The team’s stage color.
     * @return the current value
     * @param stageColor the value to set
     */
    @JsonProperty("stage_color")
    private String stageColor;
    /** The team’s stage display variant.
     * @return the current value
     * @param stageVariant the value to set
     */
    @JsonProperty("stage_variant")
    private String stageVariant;
    /** The visibility setting for viewers.
     * @return the current value
     * @param viewersSee the value to set
     */
    @JsonProperty("viewers_see")
    private Integer viewersSee;
    /** The API’s last-plan-from setting.
     * @return the current value
     * @param lastPlanFrom the value to set
     */
    @JsonProperty("last_plan_from")
    private String lastPlanFrom;

    /** The {@code default_responds_to} relationship, when supplied in the response.
     * @return the current value
     * @param defaultRespondsTo the value to set
     */
    @Relationship("default_responds_to")
    private Person defaultRespondsTo;
    /** The related service types, when supplied in the response.
     * @return the current value
     * @param serviceTypes the value to set
     */
    @Relationship("service_types")
    private List<ServiceType> serviceTypes;
    /** The related service type, when supplied in the response.
     * @return the current value
     * @param serviceType the value to set
     */
    @Relationship("service_type")
    private ServiceType serviceType;
}
