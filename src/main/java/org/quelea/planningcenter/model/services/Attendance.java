package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A person's check-in for a plan time.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/attendance">Services Attendance reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Attendance")
public class Attendance extends BaseModel {

    /** Creates an empty Attendance instance. */
    public Attendance() { }
    /** Identifier of the related Check-Ins event.
     * @return the current value
     * @param checkInsEventId the value to set
     */
    @JsonProperty("check_ins_event_id") private String checkInsEventId;
    /** Identifier of the related Check-Ins event period.
     * @return the current value
     * @param checkInsEventPeriodId the value to set
     */
    @JsonProperty("check_ins_event_period_id") private String checkInsEventPeriodId;
    /** When the person checked in.
     * @return the current value
     * @param checkedInAt the value to set
     */
    @JsonProperty("checked_in_at") private Instant checkedInAt;
    /** The related plan time, when supplied in the response.
     * @return the current value
     * @param planTime the value to set
     */
    @Relationship("plan_time") private PlanTime planTime;
    /** The related person scheduled on the plan, when supplied in the response.
     * @return the current value
     * @param planPerson the value to set
     */
    @Relationship("plan_person") private PlanPerson planPerson;
}
