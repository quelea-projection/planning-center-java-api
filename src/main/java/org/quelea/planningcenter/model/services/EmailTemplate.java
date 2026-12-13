package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A Services email template and its configurable content.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/email_template">Services EmailTemplate reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("EmailTemplate")
public class EmailTemplate extends BaseModel {

    /** Creates an empty EmailTemplate instance. */
    public EmailTemplate() { }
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
    /** The body represented as HTML.
     * @return the current value
     * @param htmlBody the value to set
     */
    @JsonProperty("html_body") private String htmlBody;
    /** The template kind.
     * @return the current value
     * @param kind the value to set
     */
    private String kind;
    /** The email subject.
     * @return the current value
     * @param subject the value to set
     */
    private String subject;
    /** The {@code template_owner} relationship, when supplied in the response.
     * @return the current value
     * @param templateOwner the value to set
     */
    @Relationship("template_owner") private Organization templateOwner;
}
