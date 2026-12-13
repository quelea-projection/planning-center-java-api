package org.quelea.planningcenter.model;

import org.quelea.planningcenter.jsonapi.annotations.Id;
import lombok.Data;

/**
 * Base class for JSON:API resources with a string resource identifier.
 */
@Data
public class BaseModel {

    /**
     * Checks whether another object can participate in this equality comparison.
     * @param other object being compared
     * @return whether the object has a compatible type
     */
    protected boolean canEqual(final Object other) {
        return other instanceof BaseModel;
    }

    /** Creates an empty BaseModel instance. */
    public BaseModel() { }

    /** JSON:API resource identifier; may be absent for a resource being created.
     * @return the current value
     * @param id the value to set
     */
    @Id
    private String id;

}
