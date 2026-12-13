package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
/**
 * A person represented in a scheduled signup.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/scheduled_person">Services ScheduledPerson reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ScheduledPerson")
public class ScheduledPerson extends BaseModel {

    /** Creates an empty ScheduledPerson instance. */
    public ScheduledPerson() { }
    /** The full display name.
     * @return the current value
     * @param fullName the value to set
     */
    @JsonProperty("full_name") private String fullName;
    /** The status reported by the API.
     * @return the current value
     * @param status the value to set
     */
    private String status;
    /** The thumbnail returned by the API.
     * @return the current value
     * @param thumbnail the value to set
     */
    private String thumbnail;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
    /** The related signup sheet, when supplied in the response.
     * @return the current value
     * @param signupSheet the value to set
     */
    @Relationship("signup_sheet") private SignupSheet signupSheet;
}
