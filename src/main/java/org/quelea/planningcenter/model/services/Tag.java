package org.quelea.planningcenter.model.services;

import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A Services tag used to categorize resources.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/tag">Services Tag reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Tag")
public class Tag extends BaseModel {

    /** Creates an empty Tag instance. */
    public Tag() { }
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** The related tag group, when supplied in the response.
     * @return the current value
     * @param tagGroup the value to set
     */
    @Relationship("tag_group") private TagGroup tagGroup;
}
