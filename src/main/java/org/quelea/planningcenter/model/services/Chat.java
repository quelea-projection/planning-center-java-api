package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.github.jasminb.jsonapi.annotations.Type;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** Services chat fields must be explicitly requested through sparse fieldsets. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Chat")
public class Chat extends BaseModel {
    @JsonProperty("group_identifiers") private List<JsonNode> groupIdentifiers;
    @JsonProperty("my_teams") private List<JsonNode> myTeams;
    private String payload;
    private List<JsonNode> people;
    private List<JsonNode> plans;
    private List<JsonNode> teams;
    @JsonProperty("teams_i_lead") private List<JsonNode> teamsILead;
}
