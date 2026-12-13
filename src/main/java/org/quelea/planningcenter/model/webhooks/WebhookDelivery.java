package org.quelea.planningcenter.model.webhooks;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A delivery attempt for a webhook event.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Delivery")
public class WebhookDelivery extends BaseModel {

    /** Creates an empty WebhookDelivery instance. */
    public WebhookDelivery() { }
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at") private Instant createdAt;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at") private Instant updatedAt;
    /** The URL of the delivered object.
     * @return the current value
     * @param objectUrl the value to set
     */
    @JsonProperty("object_url") private String objectUrl;
    /** The body sent in the delivery request.
     * @return the current value
     * @param requestBody the value to set
     */
    @ToString.Exclude @JsonProperty("request_body") private String requestBody;
    /** The headers sent in the delivery request.
     * @return the current value
     * @param requestHeaders the value to set
     */
    @ToString.Exclude @JsonProperty("request_headers") private String requestHeaders;
    /** The body received in response to delivery.
     * @return the current value
     * @param responseBody the value to set
     */
    @ToString.Exclude @JsonProperty("response_body") private String responseBody;
    /** The headers received in response to delivery.
     * @return the current value
     * @param responseHeaders the value to set
     */
    @ToString.Exclude @JsonProperty("response_headers") private String responseHeaders;
    /** The status reported by the API.
     * @return the current value
     * @param status the value to set
     */
    private Integer status;
    /** Timing information returned for the delivery.
     * @return the current value
     * @param timing the value to set
     */
    private Double timing;
    /** The related event, when supplied in the response.
     * @return the current value
     * @param event the value to set
     */
    @Relationship("event") private WebhookEvent event;
}
