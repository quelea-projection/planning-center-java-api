package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A person credited as a contributor to a plan.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/contributor">Services Contributor reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Contributor")
public class Contributor extends BaseModel {

    /** Creates an empty Contributor instance. */
    public Contributor() { }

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
    /** The action associated with the contribution.
     * @return the current value
     * @param contributableAction the value to set
     */
    @JsonProperty("contributable_action")
    private String contributableAction;
    /** The contribution category.
     * @return the current value
     * @param contributableCategory the value to set
     */
    @JsonProperty("contributable_category")
    private String contributableCategory;
    /** The type of resource associated with the contribution.
     * @return the current value
     * @param contributableType the value to set
     */
    @JsonProperty("contributable_type")
    private String contributableType;
    /** The full display name.
     * @return the current value
     * @param fullName the value to set
     */
    @JsonProperty("full_name")
    private String fullName;
    /** The URL of the photo thumbnail.
     * @return the current value
     * @param photoThumbnailUrl the value to set
     */
    @JsonProperty("photo_thumbnail_url")
    private String photoThumbnailUrl;

    /** The related plan, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan")
    private Plan plan;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person")
    private Person person;
}
