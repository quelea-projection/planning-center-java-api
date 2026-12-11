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
@Type("SignupSheetMetadata")
public class SignupSheetMetadata extends BaseModel {
    private JsonNode conflicts;
    @JsonProperty("ends_at") private Instant endsAt;
    @JsonProperty("starts_at") private Instant startsAt;
    @JsonProperty("time_name") private String timeName;
    @JsonProperty("time_type") private String timeType;
    @Relationship("plan_time") private PlanTime planTime;
}
