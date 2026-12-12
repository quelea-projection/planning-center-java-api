package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * A team identifier and reminder value associated with a plan time.
 */
@Data
@EqualsAndHashCode
public class Reminder {

    /**
     * Checks whether another object can participate in this equality comparison.
     * @param other object being compared
     * @return whether the object has a compatible type
     */
    protected boolean canEqual(final Object other) {
        return other instanceof Reminder;
    }

    /** Creates an empty Reminder instance. */
    public Reminder() { }

    /** Numeric identifier of the team receiving the reminder.
     * @return the current value
     * @param teamId the value to set
     */
    @JsonProperty("team_id")
    private int teamId;
    /** Number of days before the plan time; documented values range from zero to seven.
     * @return the current value
     * @param value the value to set
     */
    @JsonProperty("value")
    private int value;
}
