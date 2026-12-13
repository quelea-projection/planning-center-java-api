package org.quelea.planningcenter.model.services;

import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * A layout that determines how an arrangement is presented.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Layout")
public class Layout extends BaseModel {

    /** Creates an empty Layout instance. */
    public Layout() { }
}
