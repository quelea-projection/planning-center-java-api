package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.databind.JsonNode;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * Sections derived from an arrangement's chord chart.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/arrangement_sections">Services ArrangementSections reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ArrangementSections")
public class ArrangementSections extends BaseModel {

    /** Creates an empty ArrangementSections instance. */
    public ArrangementSections() { }
    /** The arrangement sections as JSON values.
     * @return the current value
     * @param sections the value to set
     */
    private List<JsonNode> sections;
}
