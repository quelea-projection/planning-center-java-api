package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A note on a plan, organized by a plan note category.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan_note">Services PlanNote reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanNote")
public class PlanNote extends BaseModel {

    /** Creates an empty PlanNote instance. */
    public PlanNote() { }
    /** The category’s display name.
     * @return the current value
     * @param categoryName the value to set
     */
    @JsonProperty("category_name") private String categoryName;
    /** The content.
     * @return the current value
     * @param content the value to set
     */
    private String content;
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at") private Instant createdAt;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at") private Instant updatedAt;
    /** The related person who created this resource, when supplied in the response.
     * @return the current value
     * @param createdBy the value to set
     */
    @Relationship("created_by") private Person createdBy;
    /** The related plan note category, when supplied in the response.
     * @return the current value
     * @param planNoteCategory the value to set
     */
    @Relationship("plan_note_category") private PlanNoteCategory planNoteCategory;
    /** The related teams, when supplied in the response.
     * @return the current value
     * @param teams the value to set
     */
    @Relationship("teams") private Team teams;
}
