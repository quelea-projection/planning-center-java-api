package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanImportMetadata")
public class PlanImportMetadata extends BaseModel {
    @JsonProperty("any_plan_people_missing_background_check")
    private boolean anyPlanPeopleMissingBackgroundCheck;
}
