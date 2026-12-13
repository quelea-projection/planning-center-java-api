package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;
import java.util.List;

/**
 * Timing information for an item within a plan time.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/item_time">Services ItemTime reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ItemTime")
public class ItemTime extends BaseModel {

    /** Creates an empty ItemTime instance. */
    public ItemTime() { }

    /** The actual start time recorded by Services LIVE.
     * @return the current value
     * @param liveStartAt the value to set
     */
    @JsonProperty("live_start_at")
    private Instant liveStartAt;
    /** The actual end time recorded by Services LIVE.
     * @return the current value
     * @param liveEndAt the value to set
     */
    @JsonProperty("live_end_at")
    private Instant liveEndAt;
    /** Whether this item time is excluded.
     * @return the current value
     * @param exclude the value to set
     */
    private boolean exclude;
    /** The length reported by the API.
     * @return the current value
     * @param length the value to set
     */
    private int length;
    /** The length offset reported by the API.
     * @return the current value
     * @param lengthOffset the value to set
     */
    @JsonProperty("length_offset")
    private int lengthOffset;

    /** The related plan item, when supplied in the response.
     * @return the current value
     * @param item the value to set
     */
    @Relationship("item")
    private Item item;
    /** The related plan time, when supplied in the response.
     * @return the current value
     * @param planTime the value to set
     */
    @Relationship("plan_time")
    private PlanTime planTime;
    /** The related plan, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan")
    private Plan plan;
}
