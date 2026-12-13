package org.quelea.planningcenter.model.services;

import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * Group of attachment types, as returned in an attachment type relationship.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/attachment_type_group">Services AttachmentTypeGroup reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("AttachmentTypeGroup")
public class AttachmentTypeGroup extends BaseModel {

    /** Creates an empty AttachmentTypeGroup instance. */
    public AttachmentTypeGroup() { }
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** Whether this group is read-only.
     * @return the current value
     * @param readonly the value to set
     */
    private Boolean readonly;
}
