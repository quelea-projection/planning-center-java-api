package org.quelea.planningcenter.model.webhooks;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("WebhookSubscription")
public class WebhookSubscription extends BaseModel {
    private boolean active;
    @JsonProperty("application_id") private String applicationId;
    @ToString.Exclude @JsonProperty("authenticity_secret") private String authenticitySecret;
    @JsonProperty("created_at") private Instant createdAt;
    @JsonProperty("updated_at") private Instant updatedAt;
    private String name;
    private String url;
}
