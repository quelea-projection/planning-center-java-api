package org.quelea.planningcenter.model.services;

import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A scheduling preference concerning a member of a person's household. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("SchedulingPreference")
public class SchedulingPreference extends BaseModel {
    private String preference;
    @Relationship("household_member") private Person householdMember;
}
