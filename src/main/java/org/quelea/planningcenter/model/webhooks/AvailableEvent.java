package org.quelea.planningcenter.model.webhooks;

import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A webhook event type available for subscription.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("AvailableEvent")
public class AvailableEvent extends BaseModel {

    /** Creates an empty AvailableEvent instance. */
    public AvailableEvent() { }
    /** The action associated with the event.
     * @return the current value
     * @param action the value to set
     */
    private String action;
    /** The Planning Center app associated with the event.
     * @return the current value
     * @param app the value to set
     */
    private String app;
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** The resource associated with the event.
     * @return the current value
     * @param resource the value to set
     */
    private String resource;
    /** The event type.
     * @return the current value
     * @param type the value to set
     */
    private String type;
    /** The API version associated with the event.
     * @return the current value
     * @param version the value to set
     */
    private String version;
}
