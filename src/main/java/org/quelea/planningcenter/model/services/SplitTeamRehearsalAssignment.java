package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * Maps a split team to the time preferences and special service times for a rehearsal.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/split_team_rehearsal_assignment">Services SplitTeamRehearsalAssignment reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SplitTeamRehearsalAssignment")
public class SplitTeamRehearsalAssignment extends BaseModel {

    /** Creates an empty SplitTeamRehearsalAssignment instance. */
    public SplitTeamRehearsalAssignment() { }
    /** The setting for scheduling special service times.
     * @return the current value
     * @param scheduleSpecialServiceTimes the value to set
     */
    @JsonProperty("schedule_special_service_times") private Boolean scheduleSpecialServiceTimes;
    /** The related team, when supplied in the response.
     * @return the current value
     * @param team the value to set
     */
    @Relationship("team") private Team team;
    /** The related time preference options, when supplied in the response.
     * @return the current value
     * @param timePreferenceOptions the value to set
     */
    @Relationship("time_preference_options") private List<TimePreferenceOption> timePreferenceOptions;
    /** The {@code included_special_service_times} relationship, when supplied in the response.
     * @return the current value
     * @param includedSpecialServiceTimes the value to set
     */
    @Relationship("included_special_service_times") private List<PlanTime> includedSpecialServiceTimes;
}
