package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
@Data @EqualsAndHashCode(callSuper = true) @Type("BlockoutException")
public class BlockoutException extends BaseModel {
    @JsonProperty("created_at") private String createdAt;
    private String date;
    @JsonProperty("updated_at") private String updatedAt;
    @Relationship("blockout") private Blockout blockout;
}
