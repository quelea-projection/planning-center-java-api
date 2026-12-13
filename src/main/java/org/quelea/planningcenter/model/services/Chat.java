package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * Services chat fields must be explicitly requested through sparse fieldsets.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/chat">Services Chat reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Chat")
public class Chat extends BaseModel {

    /** Creates an empty Chat instance. */
    public Chat() { }
    /** The chat group identifiers.
     * @return the current value
     * @param groupIdentifiers the value to set
     */
    @JsonProperty("group_identifiers") private List<JsonNode> groupIdentifiers;
    /** Chat data for the authenticated person’s teams.
     * @return the current value
     * @param myTeams the value to set
     */
    @JsonProperty("my_teams") private List<JsonNode> myTeams;
    /** The chat payload returned by the API.
     * @return the current value
     * @param payload the value to set
     */
    private String payload;
    /** People data returned by the chat endpoint.
     * @return the current value
     * @param people the value to set
     */
    private List<JsonNode> people;
    /** Plans data returned by the chat endpoint.
     * @return the current value
     * @param plans the value to set
     */
    private List<JsonNode> plans;
    /** Teams data returned by the chat endpoint.
     * @return the current value
     * @param teams the value to set
     */
    private List<JsonNode> teams;
    /** Chat data for teams led by the authenticated person.
     * @return the current value
     * @param teamsILead the value to set
     */
    @JsonProperty("teams_i_lead") private List<JsonNode> teamsILead;
}
