package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A reusable template for creating Services plans.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan_template">Services PlanTemplate reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanTemplate")
public class PlanTemplate extends BaseModel {

    /** Creates an empty PlanTemplate instance. */
    public PlanTemplate() { }
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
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
    /** The number of items.
     * @return the current value
     * @param itemCount the value to set
     */
    @JsonProperty("item_count") private int itemCount;
    /** The number of notes.
     * @return the current value
     * @param noteCount the value to set
     */
    @JsonProperty("note_count") private int noteCount;
    /** The number of teams.
     * @return the current value
     * @param teamCount the value to set
     */
    @JsonProperty("team_count") private int teamCount;
    /** Whether the plan spans multiple days.
     * @return the current value
     * @param multiDay the value to set
     */
    @JsonProperty("multi_day") private boolean multiDay;
    /** Whether the current user can view the order.
     * @return the current value
     * @param canViewOrder the value to set
     */
    @JsonProperty("can_view_order") private boolean canViewOrder;
    /** Whether order view is preferred.
     * @return the current value
     * @param prefersOrderView the value to set
     */
    @JsonProperty("prefers_order_view") private boolean prefersOrderView;
    /** Whether the resource is rehearsable.
     * @return the current value
     * @param rehearsable the value to set
     */
    private boolean rehearsable;
    /** The related service type, when supplied in the response.
     * @return the current value
     * @param serviceType the value to set
     */
    @Relationship("service_type") private ServiceType serviceType;
    /** The related person who created this resource, when supplied in the response.
     * @return the current value
     * @param createdBy the value to set
     */
    @Relationship("created_by") private Person createdBy;
    /** The related person who last updated this resource, when supplied in the response.
     * @return the current value
     * @param updatedBy the value to set
     */
    @Relationship("updated_by") private Person updatedBy;
}
