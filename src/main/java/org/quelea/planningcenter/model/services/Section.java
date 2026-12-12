package org.quelea.planningcenter.model.services;

import lombok.Data;

/**
 * A section associated with a musical arrangement.
 */
@Data
public class Section {

    /**
     * Checks whether another object can participate in this equality comparison.
     * @param other object being compared
     * @return whether the object has a compatible type
     */
    protected boolean canEqual(final Object other) {
        return other instanceof Section;
    }

    /** Creates an empty Section instance. */
    public Section() { }

    /** The display label.
     * @return the current value
     * @param label the value to set
     */
    private String label;
    /** The section number.
     * @return the current value
     * @param number the value to set
     */
    private String number;

}
