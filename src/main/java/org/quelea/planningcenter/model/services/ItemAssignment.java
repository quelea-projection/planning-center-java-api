package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A person or team position assigned to an item. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ItemAssignment")
public class ItemAssignment extends BaseModel {
    @JsonProperty("assignable_type") private String assignableType;
    @Relationship("plan") private Plan plan;
    @Relationship("item") private Item item;
    @Relationship("assignable") private ItemAssignable assignable;
}
