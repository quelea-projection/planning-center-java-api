package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A position within a Services team.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/team_position">Services TeamPosition reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("TeamPosition")
public class TeamPosition extends BaseModel implements ItemAssignable {

    /** Creates an empty TeamPosition instance. */
    public TeamPosition() { }
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** The sequence used for ordering.
     * @return the current value
     * @param sequence the value to set
     */
    private Integer sequence;
    /** Negative tag group data returned by the API.
     * @return the current value
     * @param negativeTagGroups the value to set
     */
    @JsonProperty("negative_tag_groups") private List<JsonNode> negativeTagGroups;
    /** Tag group data returned in the position attributes.
     * @return the current value
     * @param tagGroups the value to set
     */
    @JsonProperty("tag_groups") private List<JsonNode> tagGroups;
    /** Tag data returned in the position attributes.
     * @return the current value
     * @param tags the value to set
     */
    private List<JsonNode> tags;
    /** The related team, when supplied in the response.
     * @return the current value
     * @param team the value to set
     */
    @Relationship("team") private Team team;
    /** The related attachment types, when supplied in the response.
     * @return the current value
     * @param attachmentTypes the value to set
     */
    @Relationship("attachment_types") private List<AttachmentType> attachmentTypes;
    /** The {@code tags} relationship, when supplied in the response.
     * @return the current value
     * @param tagResources the value to set
     */
    @Relationship("tags") private List<Tag> tagResources;
}
