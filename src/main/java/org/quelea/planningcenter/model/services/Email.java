package org.quelea.planningcenter.model.services;

import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A person's email address in Services.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/email">Services Email reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Email")
public class Email extends BaseModel {

    /** Creates an empty Email instance. */
    public Email() { }
    /** The email address.
     * @return the current value
     * @param address the value to set
     */
    private String address;
    /** Whether this is the primary email address.
     * @return the current value
     * @param primary the value to set
     */
    private Boolean primary;
}
