package org.quelea.planningcenter.model.services;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
/** Identifier for the linked Publishing episode exposed in a Services plan. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("LinkedPublishingEpisode")
public class LinkedPublishingEpisode extends BaseModel {

    /** Creates an empty LinkedPublishingEpisode instance. */
    public LinkedPublishingEpisode() { } }
