package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A song in the Services song library, including its title and copyright information.
 *
 * <p>Arrangements and keys are accessed through their own resource paths.
 * To construct a create or update request from selected attributes, use
 * {@link org.quelea.planningcenter.service.services.SongWrite}; setters on this
 * response model do not themselves send an update.</p>
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/song">Services Song reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Song")
public class Song extends BaseModel implements Attachable {

    /** Creates an empty Song instance. */
    public Song() { }

    /**
     * Song title. On creation, Services also accepts a CCLI number as this value
     * and can fetch song metadata from it.
     * @return song title, or null if omitted
     * @param title title or CCLI number to store in this model
     */
    private String title;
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
    /** The song administrator information.
     * @return the current value
     * @param admin the value to set
     */
    private String admin;
    /** Song author information.
     * @return the current value
     * @param author the value to set
     */
    private String author;
    /** Copyright information associated with the song.
     * @return the current value
     * @param copyright the value to set
     */
    private String copyright;
    /** Whether the song is hidden in Services.
     * @return the current value
     * @param hidden the value to set
     */
    private boolean hidden;
    /** Notes associated with the resource.
     * @return the current value
     * @param notes the value to set
     */
    private String notes;
    /** The associated themes.
     * @return the current value
     * @param themes the value to set
     */
    private String themes;
    /** Short date description of when the song was last scheduled.
     * @return the current value
     * @param lastScheduledShortDates the value to set
     */
    @JsonProperty("last_scheduled_short_dates")
    private String lastScheduledShortDates;
    /** Time at which the song was last scheduled.
     * @return the current value
     * @param lastScheduledAt the value to set
     */
    @JsonProperty("last_scheduled_at")
    private Instant lastScheduledAt;
    /** CCLI song number, or the Java default of zero when omitted.
     * @return the current value
     * @param ccliNumber the value to set
     */
    @JsonProperty("ccli_number")
    private int ccliNumber;

}
