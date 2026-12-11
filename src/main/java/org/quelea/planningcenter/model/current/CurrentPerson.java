package org.quelea.planningcenter.model.current;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("Person")
public class CurrentPerson extends BaseModel {
    private String email;
    @JsonProperty("first_name") private String firstName;
    @JsonProperty("last_name") private String lastName;
    @Relationship("organization") private CurrentOrganization organization;
}
