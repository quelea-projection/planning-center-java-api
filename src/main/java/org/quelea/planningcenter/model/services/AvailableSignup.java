package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
@Data
@EqualsAndHashCode(callSuper = true)
@Type("AvailableSignup")
public class AvailableSignup extends BaseModel {
    @JsonProperty("organization_name") private String organizationName;
    @JsonProperty("planning_center_url") private String planningCenterUrl;
    @JsonProperty("service_type_name") private String serviceTypeName;
    @JsonProperty("signups_available") private Boolean signupsAvailable;
    @Relationship("organization") private Organization organization;
    @Relationship("person") private Person person;
    @Relationship("service_type") private ServiceType serviceType;
}
