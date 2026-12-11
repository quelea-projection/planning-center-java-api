package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
@Data
@EqualsAndHashCode(callSuper = true)
@Type("TextSetting")
public class TextSetting extends BaseModel {
    private String carrier;
    @JsonProperty("display_number") private String displayNumber;
    @JsonProperty("normalized_number") private String normalizedNumber;
    @JsonProperty("general_emails_enabled") private Boolean generalEmailsEnabled;
    @JsonProperty("reminders_enabled") private Boolean remindersEnabled;
    @JsonProperty("scheduling_replies_enabled") private Boolean schedulingRepliesEnabled;
    @JsonProperty("scheduling_requests_enabled") private Boolean schedulingRequestsEnabled;
}
