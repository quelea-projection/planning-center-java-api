package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A category used to control or describe access to attachments.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/attachment_type">Services AttachmentType reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("AttachmentType")
public class AttachmentType extends BaseModel {

    /** Creates an empty AttachmentType instance. */
    public AttachmentType() { }

    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** Whether this type includes chord charts.
     * @return the current value
     * @param chordCharts the value to set
     */
    @JsonProperty("chord_charts")
    private boolean chordCharts;
    /** Whether this type includes capoed chord charts.
     * @return the current value
     * @param capoedChordCharts the value to set
     */
    @JsonProperty("capoed_chord_charts")
    private boolean capoedChordCharts;
    /** Whether this type includes lyrics.
     * @return the current value
     * @param lyrics the value to set
     */
    private boolean lyrics;
    /** Alternate names for the attachment type.
     * @return the current value
     * @param alises the value to set
     */
    @JsonProperty("aliases")
    private String alises;
    /** Whether this is a built-in attachment type.
     * @return the current value
     * @param builtIn the value to set
     */
    @JsonProperty("built_in")
    private Boolean builtIn;
    /** The attachment type exclusions.
     * @return the current value
     * @param exclusions the value to set
     */
    private String exclusions;
    /** The related attachment type group, when supplied in the response.
     * @return the current value
     * @param attachmentTypeGroup the value to set
     */
    @Relationship("attachment_type_group")
    private AttachmentTypeGroup attachmentTypeGroup;
    /** Whether this type includes number charts.
     * @return the current value
     * @param numberCharts the value to set
     */
    @JsonProperty("number_charts")
    private boolean numberCharts;
    /** Whether this type includes numeral charts.
     * @return the current value
     * @param numeralCharts the value to set
     */
    @JsonProperty("numeral_charts")
    private boolean numeralCharts;

}
