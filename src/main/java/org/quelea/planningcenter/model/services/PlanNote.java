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
@Type("PlanNote")
public class PlanNote extends BaseModel {
    @JsonProperty("category_name") private String categoryName;
    private String content;
    @JsonProperty("created_at") private Instant createdAt;
    @JsonProperty("updated_at") private Instant updatedAt;
    @Relationship("created_by") private Person createdBy;
    @Relationship("plan_note_category") private PlanNoteCategory planNoteCategory;
    @Relationship("teams") private Team teams;
}
