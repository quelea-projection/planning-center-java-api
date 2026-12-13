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
 * A webhook event, including its status, payload and last delivery.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Event")
public class WebhookEvent extends BaseModel {

    /** Creates an empty WebhookEvent instance. */
    public WebhookEvent() { }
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
    /** The event payload as returned by the API.
     * @return the current value
     * @param payload the value to set
     */
    @ToString.Exclude private String payload;
    /** The status reported by the API.
     * @return the current value
     * @param status the value to set
     */
    private String status;
    /** The event UUID.
     * @return the current value
     * @param uuid the value to set
     */
    private String uuid;
    /** The related last delivery attempt, when supplied in the response.
     * @return the current value
     * @param lastDelivery the value to set
     */
    @Relationship("last_delivery") private WebhookDelivery lastDelivery;
}
