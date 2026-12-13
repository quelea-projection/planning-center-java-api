package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * An unfilled position within a plan.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/needed_position">Services NeededPosition reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("NeededPosition")
public class NeededPosition extends BaseModel {

    /** Creates an empty NeededPosition instance. */
    public NeededPosition() { }
    /** The number of positions requested.
     * @return the current value
     * @param quantity the value to set
     */
    private Integer quantity;
    /** The scheduling target.
     * @return the current value
     * @param scheduledTo the value to set
     */
    @JsonProperty("scheduled_to") private String scheduledTo;
    /** The team position’s display name.
     * @return the current value
     * @param teamPositionName the value to set
     */
    @JsonProperty("team_position_name") private String teamPositionName;
    /** The related team, when supplied in the response.
     * @return the current value
     * @param team the value to set
     */
    @Relationship("team") private Team team;
    /** The related plan, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan") private Plan plan;
    /** The {@code time} relationship, when supplied in the response.
     * @return the current value
     * @param time the value to set
     */
    @Relationship("time") private PlanTime time;
    /** The related time preference option, when supplied in the response.
     * @return the current value
     * @param timePreferenceOption the value to set
     */
    @Relationship("time_preference_option") private TimePreferenceOption timePreferenceOption;
}
