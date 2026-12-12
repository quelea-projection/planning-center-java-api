package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/** A person permitted to control Services LIVE for a service type. */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("LiveController")
public class LiveController extends BaseModel {
    @JsonProperty("created_at") private Instant createdAt;
    @JsonProperty("updated_at") private Instant updatedAt;
    @JsonProperty("full_name") private String fullName;
    @JsonProperty("photo_thumbnail_url") private String photoThumbnailUrl;
    @Relationship("person") private Person person;
}
