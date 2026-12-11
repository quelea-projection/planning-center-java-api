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
@Type("Delivery")
public class WebhookDelivery extends BaseModel {
    @JsonProperty("created_at") private Instant createdAt;
    @JsonProperty("updated_at") private Instant updatedAt;
    @JsonProperty("object_url") private String objectUrl;
    @ToString.Exclude @JsonProperty("request_body") private String requestBody;
    @ToString.Exclude @JsonProperty("request_headers") private String requestHeaders;
    @ToString.Exclude @JsonProperty("response_body") private String responseBody;
    @ToString.Exclude @JsonProperty("response_headers") private String responseHeaders;
    private Integer status;
    private Double timing;
    @Relationship("event") private WebhookEvent event;
}
