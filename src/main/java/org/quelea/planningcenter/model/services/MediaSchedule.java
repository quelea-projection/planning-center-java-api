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
@Type("MediaSchedule")
public class MediaSchedule extends BaseModel {
    @JsonProperty("plan_dates") private String planDates;
    @JsonProperty("plan_short_dates") private String planShortDates;
    @JsonProperty("plan_sort_date") private Instant planSortDate;
    @JsonProperty("service_type_name") private String serviceTypeName;
    @Relationship("plan") private Plan plan;
    @Relationship("service_type") private ServiceType serviceType;
}
