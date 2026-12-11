package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanPersonTime")
public class PlanPersonTime extends BaseModel {
    @JsonProperty("created_at") private Instant createdAt;
    private String status;
    @JsonProperty("updated_at") private Instant updatedAt;
    @Relationship("plan_time") private PlanTime planTime;
    @Relationship("plan") private Plan plan;
    @Relationship("plan_person") private PlanPerson planPerson;
}
