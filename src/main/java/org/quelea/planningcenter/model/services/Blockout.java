package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
/**
 * A period during which a person is unavailable for scheduling.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/blockout">Services Blockout reference</a>
 */
@Data @EqualsAndHashCode(callSuper = true) @Type("Blockout")
public class Blockout extends BaseModel {

    /** Creates an empty Blockout instance. */
    public Blockout() { }
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at") private String createdAt;
    /** The description.
     * @return the current value
     * @param description the value to set
     */
    private String description;
    /** The end time.
     * @return the current value
     * @param endsAt the value to set
     */
    @JsonProperty("ends_at") private String endsAt;
    /** The identifier used to group related entries.
     * @return the current value
     * @param groupIdentifier the value to set
     */
    @JsonProperty("group_identifier") private String groupIdentifier;
    /** The organization’s display name.
     * @return the current value
     * @param organizationName the value to set
     */
    @JsonProperty("organization_name") private String organizationName;
    /** The reason reported by the API.
     * @return the current value
     * @param reason the value to set
     */
    private String reason;
    /** The frequency of repetition.
     * @return the current value
     * @param repeatFrequency the value to set
     */
    @JsonProperty("repeat_frequency") private String repeatFrequency;
    /** The repetition interval.
     * @return the current value
     * @param repeatInterval the value to set
     */
    @JsonProperty("repeat_interval") private String repeatInterval;
    /** The repetition period.
     * @return the current value
     * @param repeatPeriod the value to set
     */
    @JsonProperty("repeat_period") private String repeatPeriod;
    /** The date or time until which repetition continues.
     * @return the current value
     * @param repeatUntil the value to set
     */
    @JsonProperty("repeat_until") private String repeatUntil;
    /** The blockout settings.
     * @return the current value
     * @param settings the value to set
     */
    private String settings;
    /** The sharing setting.
     * @return the current value
     * @param share the value to set
     */
    private Boolean share;
    /** The start time.
     * @return the current value
     * @param startsAt the value to set
     */
    @JsonProperty("starts_at") private String startsAt;
    /** The time zone identifier.
     * @return the current value
     * @param timeZone the value to set
     */
    @JsonProperty("time_zone") private String timeZone;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at") private String updatedAt;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
    /** The related organization, when supplied in the response.
     * @return the current value
     * @param organization the value to set
     */
    @Relationship("organization") private Organization organization;
}
