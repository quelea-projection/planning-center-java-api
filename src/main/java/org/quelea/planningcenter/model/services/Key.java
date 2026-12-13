package org.quelea.planningcenter.model.services;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
import java.time.Instant;
import java.util.List;

/**
 * A musical key associated with a song arrangement.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/key">Services Key reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Key")
public class Key extends BaseModel implements Attachable {

    /** Creates an empty Key instance. */
    public Key() { }

    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at")
    private Instant createdAt;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at")
    private Instant updatedAt;
    /** The display name.
     * @return the current value
     * @param name the value to set
     */
    private String name;
    /**
     * Alternate keys, represented as strings for compatibility with the
     * existing Java API. The documented response describes objects containing
     * a name and key, but its example shows a scalar string. This client
     * accepts a scalar string as a single entry, or an array of strings and
     * objects; object entries are preserved as JSON text. Parse those entries
     * as JSON to inspect their fields. Other array entry types are rejected.
     * @return alternate-key entries, or null when the attribute is omitted
     * @param alternateKeys alternate-key entries to store in this model
     */
    @com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = AlternateKeysDeserializer.class)
    @JsonProperty("alternate_keys")
    private List<String> alternateKeys;
    /** The ending key, with a trailing {@code m} for a minor key, for example {@code Cm}.
     * @return the current value
     * @param endingKey the value to set
     */
    @JsonProperty("ending_key")
    private String endingKey;
    /** The starting key, with a trailing {@code m} for a minor key, for example {@code Cm}.
     * @return the current value
     * @param startingKey the value to set
     */
    @JsonProperty("starting_key")
    private String startingKey;
    /** Whether the starting key is minor.
     * @return the current value
     * @param startingMinor the value to set
     */
    @JsonProperty("starting_minor")
    private boolean startingMinor;
    /** Whether the ending key is minor.
     * @return the current value
     * @param endingMinor the value to set
     */
    @JsonProperty("ending_minor")
    private boolean endingMinor;

    /** The related arrangement, when supplied in the response.
     * @return the current value
     * @param arrangement the value to set
     */
    @Relationship("arrangement")
    private Arrangement arrangement;
}
