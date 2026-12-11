package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("TagGroup")
public class TagGroup extends BaseModel {
    @JsonProperty("allow_multiple_selections") private Boolean allowMultipleSelections;
    private String name;
    private Boolean required;
    @JsonProperty("service_type_folder_name") private String serviceTypeFolderName;
    @JsonProperty("tags_for") private String tagsFor;
}
