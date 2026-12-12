package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("Team")
public class Team extends BaseModel {

    /** Temporary sparse fields; Planning Center discourages third-party use. */
    @JsonProperty("can_autoschedule") private Boolean canAutoschedule;
    /** Temporary sparse field; Planning Center discourages third-party use. */
    @JsonProperty("can_create_positions") private Boolean canCreatePositions;
    /** Temporary sparse field; Planning Center discourages third-party use. */
    @JsonProperty("can_edit_members") private Boolean canEditMembers;
    /** Temporary sparse field; Planning Center discourages third-party use. */
    @JsonProperty("can_view_settings") private Boolean canViewSettings;
    private String name;
    private int sequence;
    @JsonProperty("schedule_to")
    private String scheduleTo;
    @JsonProperty("default_status")
    private String defaultStatus;
    @JsonProperty("default_prepare_notifications")
    private boolean defaultPrepareNotifications;
    @JsonProperty("created_at")
    private Instant createdAt;
    @JsonProperty("updated_at")
    private Instant updatedAt;
    @JsonProperty("archived_at")
    private Instant archivedAt;
    @JsonProperty("assigned_directly")
    private boolean assignedDirectly;
    @JsonProperty("deleted_at")
    private Instant deletedAt;
    @JsonProperty("direct_messages_enabled")
    private Boolean directMessagesEnabled;
    @JsonProperty("rehearsal_team")
    private Boolean rehearsalTeam;
    @JsonProperty("secure_team")
    private Boolean secureTeam;
    @JsonProperty("stage_color")
    private String stageColor;
    @JsonProperty("stage_variant")
    private String stageVariant;
    @JsonProperty("viewers_see")
    private Integer viewersSee;
    @JsonProperty("last_plan_from")
    private String lastPlanFrom;

    @Relationship("default_responds_to")
    private Person defaultRespondsTo;
    @Relationship("service_types")
    private List<ServiceType> serviceTypes;
    @Relationship("service_type")
    private ServiceType serviceType;
}
