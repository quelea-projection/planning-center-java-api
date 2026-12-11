package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** Current state and permissions for a live plan. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Live")
public class Live extends BaseModel {
    @JsonProperty("can_chat") private Boolean canChat;
    @JsonProperty("can_control") private Boolean canControl;
    @JsonProperty("can_control_video_feed") private Boolean canControlVideoFeed;
    @JsonProperty("can_take_control") private Boolean canTakeControl;
    @JsonProperty("chat_room_channel") private String chatRoomChannel;
    private String dates;
    @JsonProperty("live_channel") private String liveChannel;
    @JsonProperty("series_title") private String seriesTitle;
    private String title;
}
