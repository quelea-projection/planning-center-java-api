package org.quelea.planningcenter.model.services;

import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A skipped attachment returned as a Services JSON:API resource.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/skipped_attachment">Services SkippedAttachment reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SkippedAttachment")
public class SkippedAttachment extends BaseModel {

    /** Creates an empty SkippedAttachment instance. */
    public SkippedAttachment() { }
    /** Whether the attachment was skipped.
     * @return the current value
     * @param skipped the value to set
     */
    private Boolean skipped;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
    /** The related attachment, when supplied in the response.
     * @return the current value
     * @param attachment the value to set
     */
    @Relationship("attachment") private Attachment attachment;
}
