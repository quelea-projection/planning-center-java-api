package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A category used to organize notes on Services plans.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/plan_note_category">Services PlanNoteCategory reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PlanNoteCategory")
public class PlanNoteCategory extends BaseModel {

    /** Creates an empty PlanNoteCategory instance. */
    public PlanNoteCategory() { }
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** The sequence used for ordering.
     * @return the current value
     * @param sequence the value to set
     */
    private int sequence;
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
    /** When the resource was deleted, if provided.
     * @return the current value
     * @param deletedAt the value to set
     */
    @JsonProperty("deleted_at") private Instant deletedAt;
    /** The related service type, when supplied in the response.
     * @return the current value
     * @param serviceType the value to set
     */
    @Relationship("service_type") private ServiceType serviceType;
    /** The related teams, when supplied in the response.
     * @return the current value
     * @param teams the value to set
     */
    @Relationship("teams") private Team teams;
}
