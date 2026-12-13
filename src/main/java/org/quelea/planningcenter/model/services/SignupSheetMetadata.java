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
 * Metadata returned with a plan signup sheet.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/signup_sheet_metadata">Services SignupSheetMetadata reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SignupSheetMetadata")
public class SignupSheetMetadata extends BaseModel {

    /** Creates an empty SignupSheetMetadata instance. */
    public SignupSheetMetadata() { }
    /** The conflict data returned by the API.
     * @return the current value
     * @param conflicts the value to set
     */
    private JsonNode conflicts;
    /** The end time.
     * @return the current value
     * @param endsAt the value to set
     */
    @JsonProperty("ends_at") private Instant endsAt;
    /** The start time.
     * @return the current value
     * @param startsAt the value to set
     */
    @JsonProperty("starts_at") private Instant startsAt;
    /** The plan time’s display name.
     * @return the current value
     * @param timeName the value to set
     */
    @JsonProperty("time_name") private String timeName;
    /** The time type returned by the API.
     * @return the current value
     * @param timeType the value to set
     */
    @JsonProperty("time_type") private String timeType;
    /** The related plan time, when supplied in the response.
     * @return the current value
     * @param planTime the value to set
     */
    @Relationship("plan_time") private PlanTime planTime;
}
