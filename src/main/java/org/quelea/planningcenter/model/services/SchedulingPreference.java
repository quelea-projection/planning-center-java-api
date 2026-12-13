package org.quelea.planningcenter.model.services;

import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A scheduling preference concerning a member of a person's household.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/scheduling_preference">Services SchedulingPreference reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SchedulingPreference")
public class SchedulingPreference extends BaseModel {

    /** Creates an empty SchedulingPreference instance. */
    public SchedulingPreference() { }
    /** The preference value.
     * @return the current value
     * @param preference the value to set
     */
    private String preference;
    /** The {@code household_member} relationship, when supplied in the response.
     * @return the current value
     * @param householdMember the value to set
     */
    @Relationship("household_member") private Person householdMember;
}
