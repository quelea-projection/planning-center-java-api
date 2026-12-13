package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A person who leads a Services team.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/team_leader">Services TeamLeader reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("TeamLeader")
public class TeamLeader extends BaseModel {

    /** Creates an empty TeamLeader instance. */
    public TeamLeader() { }
    /** The first name.
     * @return the current value
     * @param firstName the value to set
     */
    @JsonProperty("first_name") private String firstName;
    /** The full display name.
     * @return the current value
     * @param fullName the value to set
     */
    @JsonProperty("full_name") private String fullName;
    /** The last name.
     * @return the current value
     * @param lastName the value to set
     */
    @JsonProperty("last_name") private String lastName;
    /** The name suffix.
     * @return the current value
     * @param nameSuffix the value to set
     */
    @JsonProperty("name_suffix") private String nameSuffix;
    /** The URL of the photo thumbnail.
     * @return the current value
     * @param photoThumbnailUrl the value to set
     */
    @JsonProperty("photo_thumbnail_url") private String photoThumbnailUrl;
    /** Whether this leader schedules the team.
     * @return the current value
     * @param schedulesTeam the value to set
     */
    @JsonProperty("schedules_team") private Boolean schedulesTeam;

    /** Whether responses are sent for acceptances.
     * @return the current value
     * @param sendResponsesForAccepts the value to set
     */
    @JsonProperty("send_responses_for_accepts") private Boolean sendResponsesForAccepts;
    /** Whether responses are sent for blockouts.
     * @return the current value
     * @param sendResponsesForBlockouts the value to set
     */
    @JsonProperty("send_responses_for_blockouts") private Boolean sendResponsesForBlockouts;
    /** Whether responses are sent for declines.
     * @return the current value
     * @param sendResponsesForDeclines the value to set
     */
    @JsonProperty("send_responses_for_declines") private Boolean sendResponsesForDeclines;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
    /** The related team, when supplied in the response.
     * @return the current value
     * @param team the value to set
     */
    @Relationship("team") private Team team;
}
