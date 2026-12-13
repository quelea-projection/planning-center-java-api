package org.quelea.planningcenter.model.webhooks;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;

/**
 * A webhook subscription and its delivery configuration.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("WebhookSubscription")
public class WebhookSubscription extends BaseModel {

    /** Creates an empty WebhookSubscription instance. */
    public WebhookSubscription() { }
    /** Whether this subscription is active.
     * @return the current value
     * @param active the value to set
     */
    private boolean active;
    /** The application identifier.
     * @return the current value
     * @param applicationId the value to set
     */
    @JsonProperty("application_id") private String applicationId;
    /** The secret used to authenticate webhook deliveries; handle it as a credential.
     * @return the current value
     * @param authenticitySecret the value to set
     */
    @ToString.Exclude @JsonProperty("authenticity_secret") private String authenticitySecret;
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
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** The associated URL.
     * @return the current value
     * @param url the value to set
     */
    private String url;
}
