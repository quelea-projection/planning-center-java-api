package org.quelea.planningcenter.model.webhooks;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("Event")
public class WebhookEvent extends BaseModel {
    @JsonProperty("created_at") private Instant createdAt;
    @JsonProperty("updated_at") private Instant updatedAt;
    @ToString.Exclude private String payload;
    private String status;
    private String uuid;
    @Relationship("last_delivery") private WebhookDelivery lastDelivery;
}
