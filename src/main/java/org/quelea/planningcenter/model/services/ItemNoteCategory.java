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
@Type("ItemNoteCategory")
public class ItemNoteCategory extends BaseModel {

    @JsonProperty("created_at")
    private Instant createdAt;
    @JsonProperty("updated_at")
    private Instant updatedAt;
    @JsonProperty("deleted_at")
    private Instant deletedAt;
    private String name;
    private int sequence;
    @JsonProperty("frequently_used")
    private boolean frequentlyUsed;

    @Relationship("service_type")
    private ServiceType serviceType;
}
