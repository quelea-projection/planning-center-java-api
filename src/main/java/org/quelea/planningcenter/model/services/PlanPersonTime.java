package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * The association between a scheduled person and a plan time.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan_person_time">Services PlanPersonTime reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanPersonTime")
public class PlanPersonTime extends BaseModel {

    /** Creates an empty PlanPersonTime instance. */
    public PlanPersonTime() { }
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at") private Instant createdAt;
    /** The status reported by the API.
     * @return the current value
     * @param status the value to set
     */
    private String status;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at") private Instant updatedAt;
    /** The related plan time, when supplied in the response.
     * @return the current value
     * @param planTime the value to set
     */
    @Relationship("plan_time") private PlanTime planTime;
    /** The related plan, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan") private Plan plan;
    /** The related person scheduled on the plan, when supplied in the response.
     * @return the current value
     * @param planPerson the value to set
     */
    @Relationship("plan_person") private PlanPerson planPerson;
}
