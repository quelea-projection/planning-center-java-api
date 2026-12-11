package org.quelea.planningcenter.model.services;

import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A skipped attachment returned as a Services JSON:API resource. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SkippedAttachment")
public class SkippedAttachment extends BaseModel {
    private Boolean skipped;
    @Relationship("person") private Person person;
    @Relationship("attachment") private Attachment attachment;
}
