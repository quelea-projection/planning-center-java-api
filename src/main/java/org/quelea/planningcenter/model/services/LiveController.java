package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A person permitted to control Services LIVE for a service type.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/live_controller">Services LiveController reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("LiveController")
public class LiveController extends BaseModel {

    /** Creates an empty LiveController instance. */
    public LiveController() { }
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
    /** The full display name.
     * @return the current value
     * @param fullName the value to set
     */
    @JsonProperty("full_name") private String fullName;
    /** The URL of the photo thumbnail.
     * @return the current value
     * @param photoThumbnailUrl the value to set
     */
    @JsonProperty("photo_thumbnail_url") private String photoThumbnailUrl;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
}
