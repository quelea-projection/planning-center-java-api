package org.quelea.planningcenter.model.services;

import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A custom slide included in a Services plan item.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/custom_slide">Services CustomSlide reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("CustomSlide")
public class CustomSlide extends BaseModel {

    /** Creates an empty CustomSlide instance. */
    public CustomSlide() { }

    /** The resource body.
     * @return the current value
     * @param body the value to set
     */
    private String body;
    /** The display label.
     * @return the current value
     * @param label the value to set
     */
    private String label;
    /** The display order.
     * @return the current value
     * @param order the value to set
     */
    private int order;
    /** Whether the resource is enabled.
     * @return the current value
     * @param enabled the value to set
     */
    private boolean enabled;

    /** The related plan item, when supplied in the response.
     * @return the current value
     * @param item the value to set
     */
    @Relationship("item")
    private Item item;
    /** The related attachment, when supplied in the response.
     * @return the current value
     * @param attachment the value to set
     */
    @Relationship("attachment")
    private Attachment attachment;
}
