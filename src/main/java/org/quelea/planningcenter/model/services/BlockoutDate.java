package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
/**
 * A date or date range associated with a scheduling blockout.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/blockout_date">Services BlockoutDate reference</a>
 */
@Data @EqualsAndHashCode(callSuper = true) @Type("BlockoutDate")
public class BlockoutDate extends BaseModel {

    /** Creates an empty BlockoutDate instance. */
    public BlockoutDate() { }
    /** The end time.
     * @return the current value
     * @param endsAt the value to set
     */
    @JsonProperty("ends_at") private String endsAt;
    /** The end time in UTC.
     * @return the current value
     * @param endsAtUtc the value to set
     */
    @JsonProperty("ends_at_utc") private String endsAtUtc;
    /** The identifier used to group related entries.
     * @return the current value
     * @param groupIdentifier the value to set
     */
    @JsonProperty("group_identifier") private String groupIdentifier;
    /** The reason reported by the API.
     * @return the current value
     * @param reason the value to set
     */
    private String reason;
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
    /** The start time in UTC.
     * @return the current value
     * @param startsAtUtc the value to set
     */
    @JsonProperty("starts_at_utc") private String startsAtUtc;
    /** The time zone identifier.
     * @return the current value
     * @param timeZone the value to set
     */
    @JsonProperty("time_zone") private String timeZone;
    /** The related person, when supplied in the response.
     * @return the current value
     * @param person the value to set
     */
    @Relationship("person") private Person person;
    /** The related blockout, when supplied in the response.
     * @return the current value
     * @param blockout the value to set
     */
    @Relationship("blockout") private Blockout blockout;
}
