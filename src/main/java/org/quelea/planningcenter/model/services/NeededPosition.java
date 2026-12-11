package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** An unfilled position within a plan. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("NeededPosition")
public class NeededPosition extends BaseModel {
    private Integer quantity;
    @JsonProperty("scheduled_to") private String scheduledTo;
    @JsonProperty("team_position_name") private String teamPositionName;
    @Relationship("team") private Team team;
    @Relationship("plan") private Plan plan;
    @Relationship("time") private PlanTime time;
    @Relationship("time_preference_option") private TimePreferenceOption timePreferenceOption;
}
