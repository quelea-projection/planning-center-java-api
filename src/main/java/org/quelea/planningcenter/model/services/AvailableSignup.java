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
 * A signup opportunity available to a person for a plan.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/available_signup">Services AvailableSignup reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("AvailableSignup")
public class AvailableSignup extends BaseModel {

    /** Creates an empty AvailableSignup instance. */
    public AvailableSignup() { }
    /** The organization’s display name.
     * @return the current value
     * @param organizationName the value to set
     */
    @JsonProperty("organization_name") private String organizationName;
    /** The URL of this resource in Planning Center.
     * @return the current value
     * @param planningCenterUrl the value to set
     */
    @JsonProperty("planning_center_url") private String planningCenterUrl;
    /** The service type’s display name.
     * @return the current value
     * @param serviceTypeName the value to set
     */
    @JsonProperty("service_type_name") private String serviceTypeName;
    /** Whether signups are available.
     * @return the current value
     * @param signupsAvailable the value to set
     */
    @JsonProperty("signups_available") private Boolean signupsAvailable;
    /** The related organization, when supplied in the response.
     * @return the current value
     * @param organization the value to set
     */
    @Relationship("organization") private Organization organization;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
    /** The related service type, when supplied in the response.
     * @return the current value
     * @param serviceType the value to set
     */
    @Relationship("service_type") private ServiceType serviceType;
}
