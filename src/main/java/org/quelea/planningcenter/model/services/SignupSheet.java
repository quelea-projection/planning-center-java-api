package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
/**
 * A signup sheet for available positions on a plan.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/signup_sheet">Services SignupSheet reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SignupSheet")
public class SignupSheet extends BaseModel {

    /** Creates an empty SignupSheet instance. */
    public SignupSheet() { }
    /** The formatted times to display.
     * @return the current value
     * @param displayTimes the value to set
     */
    @JsonProperty("display_times") private String displayTimes;
    /** The group key returned by the API.
     * @return the current value
     * @param groupKey the value to set
     */
    @JsonProperty("group_key") private String groupKey;
    /** The plan’s display title.
     * @return the current value
     * @param planTitle the value to set
     */
    @JsonProperty("plan_title") private String planTitle;
    /** The position’s display name.
     * @return the current value
     * @param positionName the value to set
     */
    @JsonProperty("position_name") private String positionName;
    /** The date used for sorting.
     * @return the current value
     * @param sortDate the value to set
     */
    @JsonProperty("sort_date") private Instant sortDate;
    /** The index used for sorting.
     * @return the current value
     * @param sortIndex the value to set
     */
    @JsonProperty("sort_index") private Integer sortIndex;
    /** The team’s display name.
     * @return the current value
     * @param teamName the value to set
     */
    @JsonProperty("team_name") private String teamName;
    /** The display title.
     * @return the current value
     * @param title the value to set
     */
    private String title;
    /** The related plan, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan") private Plan plan;
    /** The related team position, when supplied in the response.
     * @return the current value
     * @param teamPosition the value to set
     */
    @Relationship("team_position") private TeamPosition teamPosition;
    /** The related team, when supplied in the response.
     * @return the current value
     * @param team the value to set
     */
    @Relationship("team") private Team team;
}
