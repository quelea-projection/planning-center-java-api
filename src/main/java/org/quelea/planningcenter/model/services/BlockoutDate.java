package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
@Data @EqualsAndHashCode(callSuper = true) @Type("BlockoutDate")
public class BlockoutDate extends BaseModel {
    @JsonProperty("ends_at") private String endsAt;
    @JsonProperty("ends_at_utc") private String endsAtUtc;
    @JsonProperty("group_identifier") private String groupIdentifier;
    private String reason;
    private Boolean share;
    @JsonProperty("starts_at") private String startsAt;
    @JsonProperty("starts_at_utc") private String startsAtUtc;
    @JsonProperty("time_zone") private String timeZone;
    @Relationship("person") private Person person;
    @Relationship("blockout") private Blockout blockout;
}
