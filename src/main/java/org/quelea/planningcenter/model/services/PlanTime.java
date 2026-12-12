package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;
import java.util.List;

/**
 * A service, rehearsal or other time belonging to a plan.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan_time">Services PlanTime reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanTime")
public class PlanTime extends BaseModel {

    /** Creates an empty PlanTime instance. */
    public PlanTime() { }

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
    /** Display name for the plan time.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** Time kind: {@code rehearsal}, {@code service}, or {@code other}.
     * @return the current value
     * @param timeType the value to set
     */
    @JsonProperty("time_type")
    private String timeType;
    /** Whether the time is marked as recorded.
     * @return the current value
     * @param recorded the value to set
     */
    private boolean recorded;
    /**
     * Team reminders decoded from either an array or a team-ID-to-value map.
     * Map keys and values must fit in Java integers.
     * @return the current value
     * @param teamReminders the value to set
     */
    @JsonProperty("team_reminders")
    @com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = TeamRemindersDeserializer.class)
    private List<Reminder> teamReminders;
    /** Team IDs; only returned when explicitly requested as a sparse field.
     * @return the current value
     * @param scheduledTeamIds the value to set
     */
    @JsonProperty("scheduled_team_ids")
    private List<String> scheduledTeamIds;
    /** Whether this service time differs from the service type's regular service times; request as a sparse field.
     * @return the current value
     * @param specialServiceTime the value to set
     */
    @JsonProperty("special_service_time")
    private Boolean specialServiceTime;
    /** Planned start time.
     * @return the current value
     * @param startsAt the value to set
     */
    @JsonProperty("starts_at")
    private Instant startsAt;
    /** Planned end time.
     * @return the current value
     * @param endsAt the value to set
     */
    @JsonProperty("ends_at")
    private Instant endsAt;
    /** Start time recorded by Services LIVE.
     * @return the current value
     * @param liveStartsAt the value to set
     */
    @JsonProperty("live_starts_at")
    private Instant liveStartsAt;
    /** End time recorded by Services LIVE.
     * @return the current value
     * @param liveEndsAt the value to set
     */
    @JsonProperty("live_ends_at")
    private Instant liveEndsAt;

    /** Teams assigned to this time, when supplied in the response.
     * @return the current value
     * @param assignedTeams the value to set
     */
    @Relationship("assigned_teams")
    private List<Team> assignedTeams;
    /** Positions assigned to this time, when supplied in the response.
     * @return the current value
     * @param assignedPositions the value to set
     */
    @Relationship("assigned_positions")
    private List<TeamPosition> assignedPositions;
}
