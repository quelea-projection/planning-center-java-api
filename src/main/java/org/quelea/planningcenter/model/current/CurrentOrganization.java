package org.quelea.planningcenter.model.current;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("Organization")
public class CurrentOrganization extends BaseModel {
    private String name;
    private String subdomain;
    @JsonProperty("time_zone") private String timeZone;
}
