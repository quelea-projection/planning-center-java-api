package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A group that organizes related Services tags.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/tag_group">Services TagGroup reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("TagGroup")
public class TagGroup extends BaseModel {

    /** Creates an empty TagGroup instance. */
    public TagGroup() { }
    /** Whether multiple selections are allowed.
     * @return the current value
     * @param allowMultipleSelections the value to set
     */
    @JsonProperty("allow_multiple_selections") private Boolean allowMultipleSelections;
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** Whether a selection is required.
     * @return the current value
     * @param required the value to set
     */
    private Boolean required;
    /** The service type folder’s display name.
     * @return the current value
     * @param serviceTypeFolderName the value to set
     */
    @JsonProperty("service_type_folder_name") private String serviceTypeFolderName;
    /** The type of resources these tags apply to.
     * @return the current value
     * @param tagsFor the value to set
     */
    @JsonProperty("tags_for") private String tagsFor;
}
