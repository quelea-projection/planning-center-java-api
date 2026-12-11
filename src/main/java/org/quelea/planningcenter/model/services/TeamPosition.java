package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("TeamPosition")
public class TeamPosition extends BaseModel implements ItemAssignable {
    private String name;
    private Integer sequence;
    @JsonProperty("negative_tag_groups") private List<JsonNode> negativeTagGroups;
    @JsonProperty("tag_groups") private List<JsonNode> tagGroups;
    private List<JsonNode> tags;
    @Relationship("team") private Team team;
    @Relationship("attachment_types") private List<AttachmentType> attachmentTypes;
    @Relationship("tags") private List<Tag> tagResources;
}
