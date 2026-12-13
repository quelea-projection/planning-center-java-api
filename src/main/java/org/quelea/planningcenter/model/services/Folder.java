package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.RelType;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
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

/**
 * A folder used to organize service types and nested folders.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/folder">Services Folder reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Folder")
public class Folder extends BaseModel {

    /** Creates an empty Folder instance. */
    public Folder() { }

    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    /** The folder container value returned by the API.
     * @return the current value
     * @param container the value to set
     */
    private String container;

    /** The related ancestor folder, when supplied in the response.
     * @return the current value
     * @param ancestor the value to set
     */
    @Relationship("ancestors")
    private Folder ancestor;
    @JsonIgnore
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private List<Folder> ancestors;

    /**
     * Returns the ancestor relationship through the original list-shaped API.
     * When the relationship is read from the server, a present singular ancestor
     * is exposed as a one-element list.
     *
     * @return the ancestor list, or {@code null} if no list or ancestor is available
     */
    public List<Folder> getAncestors() {
        if (ancestors == null && ancestor != null) {
            ancestors = new java.util.ArrayList<>();
            ancestors.add(ancestor);
        }
        return ancestors;
    }

    /**
     * Sets the list-shaped representation and uses its first entry for the
     * singular JSON:API ancestor relationship.
     *
     * @param ancestors ancestor list, or {@code null} to clear the relationship
     */
    public void setAncestors(List<Folder> ancestors) {
        this.ancestors = ancestors;
        this.ancestor = ancestors == null || ancestors.isEmpty() ? null : ancestors.get(0);
    }
    /** The related parent resource, when supplied in the response.
     * @param parent the value to set
     */
    @Relationship("parent")
    private Folder parent;
    /** The related campus, when supplied in the response.
     * @return the current value
     * @param campus the value to set
     */
    @Relationship("campus")
    private Campus campus;
    /** The related service types, when supplied in the response.
     * @return the current value
     * @param serviceTypes the value to set
     */
    @Relationship(value="service_types", relType= RelType.RELATED)
    private List<ServiceType> serviceTypes;

    /**
     * Returns the parent folder if it was provided in the response.
     *
     * @return the parent, or an empty optional when it is absent
     */
    public Optional<Folder> getParent() {
        return Optional.ofNullable(parent);
    }
}
