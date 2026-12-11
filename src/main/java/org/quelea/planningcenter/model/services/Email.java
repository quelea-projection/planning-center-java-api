package org.quelea.planningcenter.model.services;

import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A person's email address in Services. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Email")
public class Email extends BaseModel {
    private String address;
    private Boolean primary;
}
