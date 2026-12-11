package org.quelea.planningcenter.model.services;

import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** Group of attachment types, as returned in an attachment type relationship. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("AttachmentTypeGroup")
public class AttachmentTypeGroup extends BaseModel {
    private String name;
    private Boolean readonly;
}
