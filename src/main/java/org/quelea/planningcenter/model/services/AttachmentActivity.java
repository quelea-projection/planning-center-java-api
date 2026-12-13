package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.LocalDate;

/**
 * Activity information associated with a Services attachment.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/attachment_activity">Services AttachmentActivity reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("AttachmentActivity")
public class AttachmentActivity extends BaseModel {

    /** Creates an empty AttachmentActivity instance. */
    public AttachmentActivity() { }

    /** The date or time reported for this resource.
     * @return the current value
     * @param date the value to set
     */
    private LocalDate date;
    /** The URL of the attachment.
     * @return the current value
     * @param attachmentUrl the value to set
     */
    @JsonProperty("attachment_url")
    private String attachmentUrl;
    /** The type of attachment activity.
     * @return the current value
     * @param activityType the value to set
     */
    @JsonProperty("activity_type")
    private String activityType;

    /** The related attachment, when supplied in the response.
     * @return the current value
     * @param attachment the value to set
     */
    @Relationship("attachment")
    private Attachment attachment;
}
