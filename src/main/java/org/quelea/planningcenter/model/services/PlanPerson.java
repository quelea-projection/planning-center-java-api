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
@Type("PlanPerson")
public class PlanPerson extends BaseModel {
    @JsonProperty("responds_to_person_name") private String respondsToPersonName;
    @JsonProperty("scheduled_by_is_eligible_for_responds_to") private Boolean scheduledByIsEligibleForRespondsTo;
    @JsonProperty("scheduled_by_name") private String scheduledByName;


    private String status;
    @JsonProperty("created_at")
    private Instant createdAt;
    @JsonProperty("updated_at")
    private Instant updatedAt;
    private String notes;
    @JsonProperty("decline_reason")
    private String declineReason;
    private String name;
    @JsonProperty("notification_changed_by_name")
    private String notificationChangedByName;
    @JsonProperty("notification_sender_name")
    private String notificationSenderName;
    @JsonProperty("team_position_name")
    private String teamPositionName;
    @JsonProperty("photo_thumbnail")
    private String photoThumbnail;
    @JsonProperty("status_updated_at")
    private Instant statusUpdatedAt;
    @JsonProperty("notification_changed_at")
    private Instant notificationChangedAt;
    @JsonProperty("notification_prepared_at")
    private Instant notificationPreparedAt;
    @JsonProperty("notification_read_at")
    private Instant notificationReadAt;
    @JsonProperty("notification_sent_at")
    private Instant notificationSentAt;
    @JsonProperty("prepare_notification")
    private boolean prepareNotification;
    @JsonProperty("can_accept_partial")
    private boolean canAcceptPartial;

    @Relationship("person")
    private Person person;
    @Relationship("plan")
    private Plan plan;
    @Relationship("scheduled_by")
    private Person scheduledBy;
    @Relationship("service_type")
    private ServiceType serviceType;
    @Relationship("team")
    private Team team;
    @Relationship("responds_to")
    private Person respondsTo;
    @Relationship("times")
    private List<PlanTime> times;
    @Relationship("service_times")
    private List<PlanTime> serviceTimes;
    @Relationship("time_preference_options")
    private List<TimePreferenceOption> timePreferenceOptions;


}
