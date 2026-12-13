package org.quelea.planningcenter.model.current;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * Organization information returned by the Current API.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Organization")
public class CurrentOrganization extends BaseModel {

    /** Creates an empty CurrentOrganization instance. */
    public CurrentOrganization() { }
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** The organization’s Planning Center subdomain.
     * @return the current value
     * @param subdomain the value to set
     */
    private String subdomain;
    /** The time zone identifier.
     * @return the current value
     * @param timeZone the value to set
     */
    @JsonProperty("time_zone") private String timeZone;
}
