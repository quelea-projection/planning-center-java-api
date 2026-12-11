package org.quelea.planningcenter.model.services;

import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("Tag")
public class Tag extends BaseModel {
    private String name;
    @Relationship("tag_group") private TagGroup tagGroup;
}
