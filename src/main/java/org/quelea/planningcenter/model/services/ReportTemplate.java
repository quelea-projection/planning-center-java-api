package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A Planning Center report template. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ReportTemplate")
public class ReportTemplate extends BaseModel {
    private String body;
    @JsonProperty("default") private Boolean defaultTemplate;
    private String title;
    @JsonProperty("type") private String reportType;
}
