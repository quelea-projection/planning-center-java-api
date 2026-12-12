package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A person who leads a Services team. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("TeamLeader")
public class TeamLeader extends BaseModel {
    @JsonProperty("first_name") private String firstName;
    @JsonProperty("full_name") private String fullName;
    @JsonProperty("last_name") private String lastName;
    @JsonProperty("name_suffix") private String nameSuffix;
    @JsonProperty("photo_thumbnail_url") private String photoThumbnailUrl;
    @JsonProperty("schedules_team") private Boolean schedulesTeam;

    @JsonProperty("send_responses_for_accepts") private Boolean sendResponsesForAccepts;
    @JsonProperty("send_responses_for_blockouts") private Boolean sendResponsesForBlockouts;
    @JsonProperty("send_responses_for_declines") private Boolean sendResponsesForDeclines;
    @Relationship("person") private Person person;
    @Relationship("team") private Team team;
}
