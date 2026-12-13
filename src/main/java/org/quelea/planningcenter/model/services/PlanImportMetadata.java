package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * Metadata returned by a plan import operation.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan_import_metadata">Services PlanImportMetadata reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanImportMetadata")
public class PlanImportMetadata extends BaseModel {

    /** Creates an empty PlanImportMetadata instance. */
    public PlanImportMetadata() { }
    /** Whether any imported plan people are missing a background check.
     * @return the current value
     * @param anyPlanPeopleMissingBackgroundCheck the value to set
     */
    @JsonProperty("any_plan_people_missing_background_check")
    private boolean anyPlanPeopleMissingBackgroundCheck;
}
