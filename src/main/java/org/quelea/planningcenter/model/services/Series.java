package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A series that groups related Services plans.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/series">Services Series reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Series")
public class Series extends BaseModel {

    /** Creates an empty Series instance. */
    public Series() { }
    /** The original artwork.
     * @return the current value
     * @param artworkOriginal the value to set
     */
    @JsonProperty("artwork_original") private String artworkOriginal;
    /** Whether artwork exists.
     * @return the current value
     * @param hasArtwork the value to set
     */
    @JsonProperty("has_artwork") private Boolean hasArtwork;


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
    /** The artwork file name.
     * @return the current value
     * @param artworkFileName the value to set
     */
    @JsonProperty("artwork_file_name")
    private String artworkFileName;
    /** The artwork MIME content type.
     * @return the current value
     * @param artworkContentType the value to set
     */
    @JsonProperty("artwork_content_type")
    private String artworkContentType;
    /** The artwork file size.
     * @return the current value
     * @param artworkFileSize the value to set
     */
    @JsonProperty("artwork_file_size")
    private int artworkFileSize;
    /** The display title.
     * @return the current value
     * @param title the value to set
     */
    private String title;
    /** The artwork for the dashboard.
     * @return the current value
     * @param artworkForDashboard the value to set
     */
    @JsonProperty("artwork_for_dashboard")
    private String artworkForDashboard;
    /** The artwork for mobile clients.
     * @return the current value
     * @param artworkForMobile the value to set
     */
    @JsonProperty("artwork_for_mobile")
    private String artworkForMobile;
    /** The artwork for the plan.
     * @return the current value
     * @param artworkForPlan the value to set
     */
    @JsonProperty("artwork_for_plan")
    private String artworkForPlan;
}
