package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanTemplate")
public class PlanTemplate extends BaseModel {
    private String name;
    @JsonProperty("created_at") private Instant createdAt;
    @JsonProperty("updated_at") private Instant updatedAt;
    @JsonProperty("item_count") private int itemCount;
    @JsonProperty("note_count") private int noteCount;
    @JsonProperty("team_count") private int teamCount;
    @JsonProperty("multi_day") private boolean multiDay;
    @JsonProperty("can_view_order") private boolean canViewOrder;
    @JsonProperty("prefers_order_view") private boolean prefersOrderView;
    private boolean rehearsable;
    @Relationship("service_type") private ServiceType serviceType;
    @Relationship("created_by") private Person createdBy;
    @Relationship("updated_by") private Person updatedBy;
}
