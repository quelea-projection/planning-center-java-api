package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A person's check-in for a plan time. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Attendance")
public class Attendance extends BaseModel {
    @JsonProperty("check_ins_event_id") private String checkInsEventId;
    @JsonProperty("check_ins_event_period_id") private String checkInsEventPeriodId;
    @JsonProperty("checked_in_at") private Instant checkedInAt;
    @Relationship("plan_time") private PlanTime planTime;
    @Relationship("plan_person") private PlanPerson planPerson;
}
