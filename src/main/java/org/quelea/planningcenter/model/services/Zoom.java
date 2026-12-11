package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A device-specific attachment zoom level and offsets. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Zoom")
public class Zoom extends BaseModel {
    @JsonProperty("aspect_ratio") private Double aspectRatio;
    @JsonProperty("x_offset") private Double xOffset;
    @JsonProperty("y_offset") private Double yOffset;
    @JsonProperty("zoom_level") private Double zoomLevel;
    @Relationship("person") private Person person;
    @Relationship("attachable") private Attachment attachable;
    @Relationship("attachment") private Attachment attachment;
}
