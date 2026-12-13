package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.time.Instant;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
/**
 * An assignment connecting a person with a team position.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/person_team_position_assignment">Services PersonTeamPositionAssignment reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PersonTeamPositionAssignment")
public class PersonTeamPositionAssignment extends BaseModel {

    /** Creates an empty PersonTeamPositionAssignment instance. */
    public PersonTeamPositionAssignment() { }
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at") private Instant createdAt;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at") private Instant updatedAt;
    /** The preferred scheduling weeks.
     * @return the current value
     * @param preferredWeeks the value to set
     */
    @JsonProperty("preferred_weeks") private List<String> preferredWeeks;
    /** The scheduling preference.
     * @return the current value
     * @param schedulePreference the value to set
     */
    @JsonProperty("schedule_preference") private String schedulePreference;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
    /** The related team position, when supplied in the response.
     * @return the current value
     * @param teamPosition the value to set
     */
    @Relationship("team_position") private TeamPosition teamPosition;
    /** The related time preference options, when supplied in the response.
     * @return the current value
     * @param timePreferenceOptions the value to set
     */
    @Relationship("time_preference_options") private List<TimePreferenceOption> timePreferenceOptions;
}
