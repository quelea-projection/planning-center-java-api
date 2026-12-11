package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("SongSchedule")
public class SongSchedule extends BaseModel {
    @JsonProperty("arrangement_name") private String arrangementName;
    @JsonProperty("key_name") private String keyName;
    @JsonProperty("plan_dates") private String planDates;
    @JsonProperty("plan_sort_date") private String planSortDate;
    @JsonProperty("plan_visible") private boolean planVisible;
    @JsonProperty("service_type_name") private String serviceTypeName;
    @Relationship("arrangement") private Arrangement arrangement;
    @Relationship("key") private Key key;
    @Relationship("plan") private Plan plan;
    @Relationship("service_type") private ServiceType serviceType;
    @Relationship("item") private Item item;
}
