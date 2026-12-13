package org.quelea.planningcenter.model.services;

import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** Campus identifier linked from a Services folder. Campus details belong to the People API. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Campus")
public class Campus extends BaseModel {

    /** Creates an empty Campus instance. */
    public Campus() { } }
