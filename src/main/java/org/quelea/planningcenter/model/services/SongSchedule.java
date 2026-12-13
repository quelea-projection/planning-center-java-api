package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A record of a song scheduled in a plan.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/song_schedule">Services SongSchedule reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SongSchedule")
public class SongSchedule extends BaseModel {

    /** Creates an empty SongSchedule instance. */
    public SongSchedule() { }
    /** The arrangement’s display name.
     * @return the current value
     * @param arrangementName the value to set
     */
    @JsonProperty("arrangement_name") private String arrangementName;
    /** The name of the musical key.
     * @return the current value
     * @param keyName the value to set
     */
    @JsonProperty("key_name") private String keyName;
    /** The plan’s formatted dates.
     * @return the current value
     * @param planDates the value to set
     */
    @JsonProperty("plan_dates") private String planDates;
    /** The plan date used for sorting.
     * @return the current value
     * @param planSortDate the value to set
     */
    @JsonProperty("plan_sort_date") private String planSortDate;
    /** Whether the scheduled plan is visible to the scheduled person.
     * @return the current value
     * @param planVisible the value to set
     */
    @JsonProperty("plan_visible") private boolean planVisible;
    /** The service type’s display name.
     * @return the current value
     * @param serviceTypeName the value to set
     */
    @JsonProperty("service_type_name") private String serviceTypeName;
    /** The related arrangement, when supplied in the response.
     * @return the current value
     * @param arrangement the value to set
     */
    @Relationship("arrangement") private Arrangement arrangement;
    /** The related musical key, when supplied in the response.
     * @return the current value
     * @param key the value to set
     */
    @Relationship("key") private Key key;
    /** The related plan, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan") private Plan plan;
    /** The related service type, when supplied in the response.
     * @return the current value
     * @param serviceType the value to set
     */
    @Relationship("service_type") private ServiceType serviceType;
    /** The related plan item, when supplied in the response.
     * @return the current value
     * @param item the value to set
     */
    @Relationship("item") private Item item;
}
