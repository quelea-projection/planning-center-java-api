package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * Options controlling what a public plan displays.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/public_view">Services PublicView reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("PublicView")
public class PublicView extends BaseModel {

    /** Creates an empty PublicView instance. */
    public PublicView() { }
    /** The Amazon visibility setting.
     * @return the current value
     * @param amazon the value to set
     */
    private Boolean amazon;
    /** The header visibility setting.
     * @return the current value
     * @param headers the value to set
     */
    private Boolean headers;
    /** The item description visibility setting.
     * @return the current value
     * @param itemDescriptions the value to set
     */
    @JsonProperty("item_descriptions") private Boolean itemDescriptions;
    /** The item length visibility setting.
     * @return the current value
     * @param itemLengths the value to set
     */
    @JsonProperty("item_lengths") private Boolean itemLengths;
    /** The iTunes visibility setting.
     * @return the current value
     * @param itunes the value to set
     */
    private Boolean itunes;
    /** The media item visibility setting.
     * @return the current value
     * @param mediaItems the value to set
     */
    @JsonProperty("media_items") private Boolean mediaItems;
    /** The regular item visibility setting.
     * @return the current value
     * @param regularItems the value to set
     */
    @JsonProperty("regular_items") private Boolean regularItems;
    /** The series and plan title visibility setting.
     * @return the current value
     * @param seriesAndPlanTitles the value to set
     */
    @JsonProperty("series_and_plan_titles") private Boolean seriesAndPlanTitles;
    /** The series artwork visibility setting.
     * @return the current value
     * @param seriesArtwork the value to set
     */
    @JsonProperty("series_artwork") private Boolean seriesArtwork;
    /** The service time visibility setting.
     * @return the current value
     * @param serviceTimes the value to set
     */
    @JsonProperty("service_times") private Boolean serviceTimes;
    /** The song item visibility setting.
     * @return the current value
     * @param songItems the value to set
     */
    @JsonProperty("song_items") private Boolean songItems;
    /** The Spotify visibility setting.
     * @return the current value
     * @param spotify the value to set
     */
    private Boolean spotify;
    /** The Vimeo visibility setting.
     * @return the current value
     * @param vimeo the value to set
     */
    private Boolean vimeo;
    /** The YouTube visibility setting.
     * @return the current value
     * @param youtube the value to set
     */
    private Boolean youtube;
}
