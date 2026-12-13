package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A device-specific attachment zoom level and offsets.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/zoom">Services Zoom reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Zoom")
public class Zoom extends BaseModel {

    /** Creates an empty Zoom instance. */
    public Zoom() { }
    /** The image aspect ratio.
     * @return the current value
     * @param aspectRatio the value to set
     */
    @JsonProperty("aspect_ratio") private Double aspectRatio;
    /** The horizontal offset.
     * @return the current value
     * @param xOffset the value to set
     */
    @JsonProperty("x_offset") private Double xOffset;
    /** The vertical offset.
     * @return the current value
     * @param yOffset the value to set
     */
    @JsonProperty("y_offset") private Double yOffset;
    /** The zoom level.
     * @return the current value
     * @param zoomLevel the value to set
     */
    @JsonProperty("zoom_level") private Double zoomLevel;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
    /** The {@code attachable} relationship, when supplied in the response.
     * @return the current value
     * @param attachable the value to set
     */
    @Relationship("attachable") private Attachment attachable;
    /** The related attachment, when supplied in the response.
     * @return the current value
     * @param attachment the value to set
     */
    @Relationship("attachment") private Attachment attachment;
}
