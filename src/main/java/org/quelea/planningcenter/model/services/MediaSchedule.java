package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A record of a media resource scheduled in a plan.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/media_schedule">Services MediaSchedule reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("MediaSchedule")
public class MediaSchedule extends BaseModel {

    /** Creates an empty MediaSchedule instance. */
    public MediaSchedule() { }
    /** The plan’s formatted dates.
     * @return the current value
     * @param planDates the value to set
     */
    @JsonProperty("plan_dates") private String planDates;
    /** The plan’s abbreviated formatted dates.
     * @return the current value
     * @param planShortDates the value to set
     */
    @JsonProperty("plan_short_dates") private String planShortDates;
    /** The plan date used for sorting.
     * @return the current value
     * @param planSortDate the value to set
     */
    @JsonProperty("plan_sort_date") private Instant planSortDate;
    /** The service type’s display name.
     * @return the current value
     * @param serviceTypeName the value to set
     */
    @JsonProperty("service_type_name") private String serviceTypeName;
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
}
