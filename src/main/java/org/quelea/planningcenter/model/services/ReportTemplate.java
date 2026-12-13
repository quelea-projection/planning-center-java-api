package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A Planning Center report template.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/report_template">Services ReportTemplate reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ReportTemplate")
public class ReportTemplate extends BaseModel {

    /** Creates an empty ReportTemplate instance. */
    public ReportTemplate() { }
    /** The resource body.
     * @return the current value
     * @param body the value to set
     */
    private String body;
    /** Whether this is the default template.
     * @return the current value
     * @param defaultTemplate the value to set
     */
    @JsonProperty("default") private Boolean defaultTemplate;
    /** The display title.
     * @return the current value
     * @param title the value to set
     */
    private String title;
    /** The report type.
     * @return the current value
     * @param reportType the value to set
     */
    @JsonProperty("type") private String reportType;
}
