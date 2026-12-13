package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A note attached to a plan item in a particular note category.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/item_note">Services ItemNote reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ItemNote")
public class ItemNote extends BaseModel {

    /** Creates an empty ItemNote instance. */
    public ItemNote() { }

    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    /** The content.
     * @return the current value
     * @param content the value to set
     */
    private String content;
    /** The category’s display name.
     * @return the current value
     * @param categoryName the value to set
     */
    @JsonProperty("category_name")
    private String categoryName;

    /** The related plan item, when supplied in the response.
     * @return the current value
     * @param item the value to set
     */
    @Relationship("item")
    private Item item;
    /** The related item note category, when supplied in the response.
     * @return the current value
     * @param itemNoteCategory the value to set
     */
    @Relationship("item_note_category")
    private ItemNoteCategory itemNoteCategory;
}
