package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * Current state and permissions for a live plan.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/live">Services Live reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Live")
public class Live extends BaseModel {

    /** Creates an empty Live instance. */
    public Live() { }
    /** Whether the current user can use chat.
     * @return the current value
     * @param canChat the value to set
     */
    @JsonProperty("can_chat") private Boolean canChat;
    /** Whether the current user can control Services LIVE.
     * @return the current value
     * @param canControl the value to set
     */
    @JsonProperty("can_control") private Boolean canControl;
    /** Whether the current user can control the video feed.
     * @return the current value
     * @param canControlVideoFeed the value to set
     */
    @JsonProperty("can_control_video_feed") private Boolean canControlVideoFeed;
    /** Whether the current user can take control.
     * @return the current value
     * @param canTakeControl the value to set
     */
    @JsonProperty("can_take_control") private Boolean canTakeControl;
    /** The chat room channel.
     * @return the current value
     * @param chatRoomChannel the value to set
     */
    @JsonProperty("chat_room_channel") private String chatRoomChannel;
    /** The formatted dates.
     * @return the current value
     * @param dates the value to set
     */
    private String dates;
    /** The Services LIVE channel.
     * @return the current value
     * @param liveChannel the value to set
     */
    @JsonProperty("live_channel") private String liveChannel;
    /** The series title.
     * @return the current value
     * @param seriesTitle the value to set
     */
    @JsonProperty("series_title") private String seriesTitle;
    /** The display title.
     * @return the current value
     * @param title the value to set
     */
    private String title;
}
