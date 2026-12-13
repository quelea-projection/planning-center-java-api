package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
/**
 * A text setting associated with a Services resource.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/text_setting">Services TextSetting reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("TextSetting")
public class TextSetting extends BaseModel {

    /** Creates an empty TextSetting instance. */
    public TextSetting() { }
    /** The messaging carrier.
     * @return the current value
     * @param carrier the value to set
     */
    private String carrier;
    /** The number formatted for display.
     * @return the current value
     * @param displayNumber the value to set
     */
    @JsonProperty("display_number") private String displayNumber;
    /** The normalized phone number.
     * @return the current value
     * @param normalizedNumber the value to set
     */
    @JsonProperty("normalized_number") private String normalizedNumber;
    /** Whether general emails are enabled.
     * @return the current value
     * @param generalEmailsEnabled the value to set
     */
    @JsonProperty("general_emails_enabled") private Boolean generalEmailsEnabled;
    /** Whether reminders are enabled.
     * @return the current value
     * @param remindersEnabled the value to set
     */
    @JsonProperty("reminders_enabled") private Boolean remindersEnabled;
    /** Whether scheduling replies are enabled.
     * @return the current value
     * @param schedulingRepliesEnabled the value to set
     */
    @JsonProperty("scheduling_replies_enabled") private Boolean schedulingRepliesEnabled;
    /** Whether scheduling requests are enabled.
     * @return the current value
     * @param schedulingRequestsEnabled the value to set
     */
    @JsonProperty("scheduling_requests_enabled") private Boolean schedulingRequestsEnabled;
}
