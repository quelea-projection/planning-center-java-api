package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import java.time.Instant;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PersonTeamPositionAssignment")
public class PersonTeamPositionAssignment extends BaseModel {
    @JsonProperty("created_at") private Instant createdAt;
    @JsonProperty("updated_at") private Instant updatedAt;
    @JsonProperty("preferred_weeks") private List<String> preferredWeeks;
    @JsonProperty("schedule_preference") private String schedulePreference;
    @Relationship("person") private Person person;
    @Relationship("team_position") private TeamPosition teamPosition;
    @Relationship("time_preference_options") private List<TimePreferenceOption> timePreferenceOptions;
}
