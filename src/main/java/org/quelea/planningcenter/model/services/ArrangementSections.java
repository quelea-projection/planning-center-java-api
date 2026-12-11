package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.jasminb.jsonapi.annotations.Type;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** Sections derived from an arrangement's chord chart. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("ArrangementSections")
public class ArrangementSections extends BaseModel {
    private List<JsonNode> sections;
}
