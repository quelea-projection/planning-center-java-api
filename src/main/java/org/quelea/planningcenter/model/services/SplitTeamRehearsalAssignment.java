package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** Maps a split team to the time preferences and special service times for a rehearsal. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SplitTeamRehearsalAssignment")
public class SplitTeamRehearsalAssignment extends BaseModel {
    @JsonProperty("schedule_special_service_times") private Boolean scheduleSpecialServiceTimes;
    @Relationship("team") private Team team;
    @Relationship("time_preference_options") private List<TimePreferenceOption> timePreferenceOptions;
    @Relationship("included_special_service_times") private List<PlanTime> includedSpecialServiceTimes;
}
