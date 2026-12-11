package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SignupSheet")
public class SignupSheet extends BaseModel {
    @JsonProperty("display_times") private String displayTimes;
    @JsonProperty("group_key") private String groupKey;
    @JsonProperty("plan_title") private String planTitle;
    @JsonProperty("position_name") private String positionName;
    @JsonProperty("sort_date") private Instant sortDate;
    @JsonProperty("sort_index") private Integer sortIndex;
    @JsonProperty("team_name") private String teamName;
    private String title;
    @Relationship("plan") private Plan plan;
    @Relationship("team_position") private TeamPosition teamPosition;
    @Relationship("team") private Team team;
}
