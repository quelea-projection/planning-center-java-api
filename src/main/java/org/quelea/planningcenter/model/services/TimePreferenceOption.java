package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A time preference option associated with scheduling.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/time_preference_option">Services TimePreferenceOption reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("TimePreferenceOption")
public class TimePreferenceOption extends BaseModel {

    /** Creates an empty TimePreferenceOption instance. */
    public TimePreferenceOption() { }

    /** The day of the week.
     * @return the current value
     * @param dayOfWeek the value to set
     */
    @JsonProperty("day_of_week")
    private Integer dayOfWeek;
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
    /** The description.
     * @return the current value
     * @param description the value to set
     */
    private String description;
    /** The index used for sorting.
     * @return the current value
     * @param sortIndex the value to set
     */
    @JsonProperty("sort_index")
    private String sortIndex;
    /** The time type returned by the API.
     * @return the current value
     * @param timeType the value to set
     */
    @JsonProperty("time_type")
    private String timeType;
    /** The minute of the day used by the time preference.
     * @return the current value
     * @param minuteOfDay the value to set
     */
    @JsonProperty("minute_of_day")
    private int minuteOfDay;
    /** The start time.
     * @return the current value
     * @param startsAt the value to set
     */
    @JsonProperty("starts_at")
    private Instant startsAt;


}
