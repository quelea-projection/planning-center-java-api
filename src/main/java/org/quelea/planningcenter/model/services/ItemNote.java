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
@Type("ItemNote")
public class ItemNote extends BaseModel {

    @JsonProperty("created_at")
    private Instant createdAt;
    @JsonProperty("updated_at")
    private Instant updatedAt;
    private String content;
    @JsonProperty("category_name")
    private String categoryName;

    @Relationship("item")
    private Item item;
    @Relationship("item_note_category")
    private ItemNoteCategory itemNoteCategory;
}
