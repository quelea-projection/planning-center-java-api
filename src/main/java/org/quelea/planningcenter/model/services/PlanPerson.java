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
 * A person scheduled on a plan, including their response and scheduling details.
 *
 * <p>Some identifying attributes are sparse fields and must be requested
 * explicitly. Relationships such as the person, plan and team depend on the
 * response and requested includes. A missing relationship is not evidence that
 * the person or plan does not exist.</p>
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan_person">Services PlanPerson reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanPerson")
public class PlanPerson extends BaseModel {

    /** Creates an empty PlanPerson instance. */
    public PlanPerson() { }
    /** The name of the person who receives responses; request as a sparse field.
     * @return the current value
     * @param respondsToPersonName the value to set
     */
    @JsonProperty("responds_to_person_name") private String respondsToPersonName;
    /** Whether the scheduling person is eligible to receive responses; request as a sparse field.
     * @return the current value
     * @param scheduledByIsEligibleForRespondsTo the value to set
     */
    @JsonProperty("scheduled_by_is_eligible_for_responds_to") private Boolean scheduledByIsEligibleForRespondsTo;
    /** The name of the person who scheduled the assignment; request as a sparse field.
     * @return the current value
     * @param scheduledByName the value to set
     */
    @JsonProperty("scheduled_by_name") private String scheduledByName;


    /**
     * Scheduled person's response status for the plan. The documented values
     * accepted by the API are {@code C}, {@code U}, {@code D},
     * {@code Confirmed}, {@code Unconfirmed}, and {@code Declined}.
     * @return status reported by the API, or null when omitted
     * @param status status to store in this model
     */
    private String status;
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
    /** Notes associated with the scheduled person.
     * @return the current value
     * @param notes the value to set
     */
    private String notes;
    /** Reason supplied when declining the assignment.
     * @return the current value
     * @param declineReason the value to set
     */
    @JsonProperty("decline_reason")
    private String declineReason;
    /** Display name of the scheduled person.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** The name of the person who changed the notification.
     * @return the current value
     * @param notificationChangedByName the value to set
     */
    @JsonProperty("notification_changed_by_name")
    private String notificationChangedByName;
    /** The name of the person who sent the notification.
     * @return the current value
     * @param notificationSenderName the value to set
     */
    @JsonProperty("notification_sender_name")
    private String notificationSenderName;
    /** Display name of the scheduled team position.
     * @return the current value
     * @param teamPositionName the value to set
     */
    @JsonProperty("team_position_name")
    private String teamPositionName;
    /** The photo thumbnail.
     * @return the current value
     * @param photoThumbnail the value to set
     */
    @JsonProperty("photo_thumbnail")
    private String photoThumbnail;
    /** Time at which the response status was updated.
     * @return the current value
     * @param statusUpdatedAt the value to set
     */
    @JsonProperty("status_updated_at")
    private Instant statusUpdatedAt;
    /** When the notification was changed.
     * @return the current value
     * @param notificationChangedAt the value to set
     */
    @JsonProperty("notification_changed_at")
    private Instant notificationChangedAt;
    /** Time at which a scheduling notification was prepared.
     * @return the current value
     * @param notificationPreparedAt the value to set
     */
    @JsonProperty("notification_prepared_at")
    private Instant notificationPreparedAt;
    /** Time at which a scheduling notification was read.
     * @return the current value
     * @param notificationReadAt the value to set
     */
    @JsonProperty("notification_read_at")
    private Instant notificationReadAt;
    /** Time at which a scheduling notification was sent.
     * @return the current value
     * @param notificationSentAt the value to set
     */
    @JsonProperty("notification_sent_at")
    private Instant notificationSentAt;
    /** Whether a scheduling notification should be prepared.
     * @return the current value
     * @param prepareNotification the value to set
     */
    @JsonProperty("prepare_notification")
    private boolean prepareNotification;
    /** Whether a split-team assignment can be accepted for one time and declined for another.
     * @return the current value
     * @param canAcceptPartial the value to set
     */
    @JsonProperty("can_accept_partial")
    private boolean canAcceptPartial;

    /** Person scheduled on the plan, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person")
    private Person person;
    /** Plan containing the assignment, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan")
    private Plan plan;
    /** Person who scheduled this assignment, when supplied in the response.
     * @return the current value
     * @param scheduledBy the value to set
     */
    @Relationship("scheduled_by")
    private Person scheduledBy;
    /** Service type of the assignment, when supplied in the response.
     * @return the current value
     * @param serviceType the value to set
     */
    @Relationship("service_type")
    private ServiceType serviceType;
    /** Team for the assignment, when supplied in the response.
     * @return the current value
     * @param team the value to set
     */
    @Relationship("team")
    private Team team;
    /** Person to whom the assignee responds, when supplied in the response.
     * @return the current value
     * @param respondsTo the value to set
     */
    @Relationship("responds_to")
    private Person respondsTo;
    /** Plan times associated with this assignment, when supplied in the response.
     * @return the current value
     * @param times the value to set
     */
    @Relationship("times")
    private List<PlanTime> times;
    /** Service times associated with this assignment, when supplied in the response.
     * @return the current value
     * @param serviceTimes the value to set
     */
    @Relationship("service_times")
    private List<PlanTime> serviceTimes;
    /** Associated scheduling time preferences, when supplied in the response.
     * @return the current value
     * @param timePreferenceOptions the value to set
     */
    @Relationship("time_preference_options")
    private List<TimePreferenceOption> timePreferenceOptions;


}
