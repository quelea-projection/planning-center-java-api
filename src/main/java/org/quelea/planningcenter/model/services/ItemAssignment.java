package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A person or team position assigned to an item.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/item_assignment">Services ItemAssignment reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ItemAssignment")
public class ItemAssignment extends BaseModel {

    /** Creates an empty ItemAssignment instance. */
    public ItemAssignment() { }
    /** The type of resource assigned to the item.
     * @return the current value
     * @param assignableType the value to set
     */
    @JsonProperty("assignable_type") private String assignableType;
    /** The related plan, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan") private Plan plan;
    /** The related plan item, when supplied in the response.
     * @return the current value
     * @param item the value to set
     */
    @Relationship("item") private Item item;
    /** The related resource assigned to the item, when supplied in the response.
     * @return the current value
     * @param assignable the value to set
     */
    @Relationship("assignable") private ItemAssignable assignable;
}
