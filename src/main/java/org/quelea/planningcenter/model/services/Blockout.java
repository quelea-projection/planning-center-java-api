package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
@Data @EqualsAndHashCode(callSuper = true) @Type("Blockout")
public class Blockout extends BaseModel {
    @JsonProperty("created_at") private String createdAt;
    private String description;
    @JsonProperty("ends_at") private String endsAt;
    @JsonProperty("group_identifier") private String groupIdentifier;
    @JsonProperty("organization_name") private String organizationName;
    private String reason;
    @JsonProperty("repeat_frequency") private String repeatFrequency;
    @JsonProperty("repeat_interval") private String repeatInterval;
    @JsonProperty("repeat_period") private String repeatPeriod;
    @JsonProperty("repeat_until") private String repeatUntil;
    private String settings;
    private Boolean share;
    @JsonProperty("starts_at") private String startsAt;
    @JsonProperty("time_zone") private String timeZone;
    @JsonProperty("updated_at") private String updatedAt;
    @Relationship("person") private Person person;
    @Relationship("organization") private Organization organization;
}
