package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.jasminb.jsonapi.RelType;
import com.github.jasminb.jsonapi.annotations.Relationship;
import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("Folder")
public class Folder extends BaseModel {

    @JsonProperty("created_at")
    private Instant createdAt;
    private String name;
    @JsonProperty("updated_at")
    private Instant updatedAt;
    private String container;

    @Relationship("ancestors")
    private Folder ancestor;
    @JsonIgnore
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private List<Folder> ancestors;

    /** Returns the documented singular ancestor in the original list-shaped API. */
    public List<Folder> getAncestors() {
        if (ancestors == null && ancestor != null) {
            ancestors = new java.util.ArrayList<>();
            ancestors.add(ancestor);
        }
        return ancestors;
    }

    public void setAncestors(List<Folder> ancestors) {
        this.ancestors = ancestors;
        this.ancestor = ancestors == null || ancestors.isEmpty() ? null : ancestors.get(0);
    }
    @Relationship("parent")
    private Folder parent;
    @Relationship("campus")
    private Campus campus;
    @Relationship(value="service_types", relType= RelType.RELATED)
    private List<ServiceType> serviceTypes;

    public Optional<Folder> getParent() {
        return Optional.ofNullable(parent);
    }
}
