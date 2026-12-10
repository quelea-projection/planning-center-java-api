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
@Type("PlanTime")
public class PlanTime extends BaseModel {

    @JsonProperty("created_at")
    private Instant createdAt;
    @JsonProperty("updated_at")
    private Instant updatedAt;
    private String name;
    @JsonProperty("time_type")
    private String timeType;
    private boolean recorded;
    @JsonProperty("team_reminders")
    private List<Reminder> teamReminders;
    @JsonProperty("starts_at")
    private Instant startsAt;
    @JsonProperty("ends_at")
    private Instant endsAt;
    @JsonProperty("live_starts_at")
    private Instant liveStartsAt;
    @JsonProperty("live_ends_at")
    private Instant liveEndsAt;

    @Relationship("assigned_teams")
    private List<Team> assignedTeams;
}
