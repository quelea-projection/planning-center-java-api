package org.quelea.planningcenter.model.current;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * The authenticated person as represented by the Current API.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Person")
public class CurrentPerson extends BaseModel {

    /** Creates an empty CurrentPerson instance. */
    public CurrentPerson() { }
    /** The email address.
     * @return the current value
     * @param email the value to set
     */
    private String email;
    /** The first name.
     * @return the current value
     * @param firstName the value to set
     */
    @JsonProperty("first_name") private String firstName;
    /** The last name.
     * @return the current value
     * @param lastName the value to set
     */
    @JsonProperty("last_name") private String lastName;
    /** The related organization, when supplied in the response.
     * @return the current value
     * @param organization the value to set
     */
    @Relationship("organization") private CurrentOrganization organization;
}
