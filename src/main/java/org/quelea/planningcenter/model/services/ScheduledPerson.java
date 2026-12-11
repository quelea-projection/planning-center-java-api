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
@Type("ScheduledPerson")
public class ScheduledPerson extends BaseModel {
    @JsonProperty("full_name") private String fullName;
    private String status;
    private String thumbnail;
    @Relationship("person") private Person person;
    @Relationship("signup_sheet") private SignupSheet signupSheet;
}
