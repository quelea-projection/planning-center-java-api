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
 * An item in a plan order, such as a song or other service element.
 *
 * <p>Items can refer to a song, arrangement, key, media or attachments through
 * JSON:API relationships. Relationship properties depend on the response and
 * requested includes; a null property is not proof that no relationship exists.
 * {@link org.quelea.planningcenter.service.services.ItemWrite} builds a request
 * document from caller-selected attributes.</p>
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/item">Services Item reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Item")
public class Item extends BaseModel implements Attachable {

    /** Creates an empty Item instance. */
    public Item() { }
    /** Leaders assigned to the item; only returned when explicitly requested as a sparse field.
     * @return the current value
     * @param assignedLeaderIds the value to set
     */
    @JsonProperty("assigned_leader_ids") private List<com.fasterxml.jackson.databind.JsonNode> assignedLeaderIds;
    /** Unfilled positions assigned to the item; only returned when explicitly requested as a sparse field.
     * @return the current value
     * @param assignedUnfilledPositionIds the value to set
     */
    @JsonProperty("assigned_unfilled_position_ids") private List<com.fasterxml.jackson.databind.JsonNode> assignedUnfilledPositionIds;


    /** Display title of the plan item.
     * @return the current value
     * @param title the value to set
     */
    private String title;
    /** Order of the item within the plan.
     * @return the current value
     * @param sequence the value to set
     */
    private int sequence;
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
    /** The length reported by the API.
     * @return the current value
     * @param length the value to set
     */
    private int length;
    /**
     * Item kind: {@code song}, {@code header}, {@code media}, or {@code item}.
     * The API accepts this attribute only on creation, and the only explicit
     * value it accepts there is {@code header}. Omitting it creates an ordinary
     * item; a song or media relationship creates the corresponding kind.
     * @return item kind, or null if omitted from the response
     * @param itemType item kind to store in this model
     */
    @JsonProperty("item_type")
    private String itemType;
    /** HTML details associated with the item.
     * @return the current value
     * @param htmlDetails the value to set
     */
    @JsonProperty("html_details")
    private String htmlDetails;
    /** Position relative to the service: {@code pre}, {@code during}, or {@code post}.
     * @return the current value
     * @param servicePosition the value to set
     */
    @JsonProperty("service_position")
    private String servicePosition;
    /** The description.
     * @return the current value
     * @param description the value to set
     */
    private String description;
    /** The name of the musical key.
     * @return the current value
     * @param keyName the value to set
     */
    @JsonProperty("key_name")
    private String keyName;
    /** Labels and numbers describing the selected arrangement sections in order.
     * @return the current value
     * @param customArrangementSequence the value to set
     */
    @JsonProperty("custom_arrangement_sequence")
    private List<String> customArrangementSequence;
    /** The abbreviated custom arrangement sequence.
     * @return the current value
     * @param customArrangementSequenceShort the value to set
     */
    @JsonProperty("custom_arrangement_sequence_short")
    private List<String> customArrangementSequenceShort;
    /** The detailed custom arrangement sequence.
     * @return the current value
     * @param customArrangementSequenceFull the value to set
     */
    @JsonProperty("custom_arrangement_sequence_full")
    private List<String> customArrangementSequenceFull;

    /** Assignments for the item, when supplied in the response.
     * @return the current value
     * @param itemAssignments the value to set
     */
    @Relationship("item_assignments")
    private List<ItemAssignment> itemAssignments;
    /** Notes attached to the item, when supplied in the response.
     * @return the current value
     * @param itemNotes the value to set
     */
    @Relationship("item_notes")
    private List<ItemNote> itemNotes;
    /** Item timing records, when supplied in the response.
     * @return the current value
     * @param itemTimes the value to set
     */
    @Relationship("item_times")
    private List<ItemTime> itemTimes;
    /** Media selected for the item, when supplied in the response.
     * @return the current value
     * @param media the value to set
     */
    @Relationship("media")
    private Media media;
    /** Attachment selected for the item, when supplied in the response.
     * @return the current value
     * @param selectedAttachment the value to set
     */
    @Relationship("selected_attachment")
    private Attachment selectedAttachment;

    /** Plan containing the item, when supplied in the response.
     * @return the current value
     * @param plan the value to set
     */
    @Relationship("plan")
    private Plan plan;
    /** Song selected for the item, when supplied in the response.
     * @return the current value
     * @param song the value to set
     */
    @Relationship("song")
    private Song song;
    /** Arrangement selected for the item, when supplied in the response.
     * @return the current value
     * @param arrangement the value to set
     */
    @Relationship("arrangement")
    private Arrangement arrangement;
    /** Key selected for the item, when supplied in the response.
     * @return the current value
     * @param key the value to set
     */
    @Relationship("key")
    private Key key;
    /** Selected layout, when supplied in the response.
     * @return the current value
     * @param selectedLayout the value to set
     */
    @Relationship("selected_layout")
    private Layout selectedLayout;
    /** Selected background attachment, when supplied in the response.
     * @return the current value
     * @param selectedBackground the value to set
     */
    @Relationship("selected_background")
    private Attachment selectedBackground;
}
