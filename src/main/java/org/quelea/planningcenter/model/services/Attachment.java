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
 * A file or link attached to a Services resource, together with its metadata and relationships.
 *
 * <p>For supported attachment scopes, the open and preview actions on
 * {@link org.quelea.planningcenter.service.services.AttachmentService} return
 * an {@link AttachmentActivity} containing a generated file URL. Preview can
 * return HTTP 404 when no preview is available.</p>
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/attachment">Services Attachment reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Attachment")
public class Attachment extends BaseModel {

    /** Creates an empty Attachment instance. */
    public Attachment() { }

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
    /**
     * Shared Music Stand page order. Page numbers start at one; zero inserts a
     * blank page. Blank pages are omitted from responses unless the request
     * includes {@code blank_pages=true}. An individual user can override the
     * shared order with a personal PageOrder.
     * @return shared page order, or null when omitted
     * @param pageOrder shared page order to store in this model
     */
    @JsonProperty("page_order")
    private String pageOrder;
    /** When the resource was deleted, if provided.
     * @return the current value
     * @param deletedAt the value to set
     */
    @JsonProperty("deleted_at")
    private Instant deletedAt;
    /** The type of resource to which the attachment belongs.
     * @return the current value
     * @param attachableType the value to set
     */
    @JsonProperty("attachable_type")
    private String attachableType;
    /** The content.
     * @return the current value
     * @param content the value to set
     */
    private String content;
    /** Whether the attachment should be imported into item details.
     * @return the current value
     * @param importToItemDetails the value to set
     */
    @JsonProperty("import_to_item_details")
    private Boolean importToItemDetails;
    /** The number of purchased licenses.
     * @return the current value
     * @param licensesPurchased the value to set
     */
    @JsonProperty("licenses_purchased")
    private Integer licensesPurchased;
    /** The number of remaining licenses.
     * @return the current value
     * @param licensesRemaining the value to set
     */
    @JsonProperty("licenses_remaining")
    private Integer licensesRemaining;
    /** The number of used licenses.
     * @return the current value
     * @param licensesUsed the value to set
     */
    @JsonProperty("licenses_used")
    private Integer licensesUsed;
    /** Name of the attached file.
     * @return the current value
     * @param filename the value to set
     */
    private String filename;
    /** File size reported by the API.
     * @return the current value
     * @param fileSize the value to set
     */
    @JsonProperty("file_size")
    private int fileSize;
    /** MIME content type supplied for the attachment.
     * @return the current value
     * @param contentType the value to set
     */
    @JsonProperty("content_type")
    private String contentType;
    /** Display name of the attachment.
     * @return the current value
     * @param displayName the value to set
     */
    @JsonProperty("display_name")
    private String displayName;
    /** The file type reported by the API.
     * @return the current value
     * @param filetype the value to set
     */
    private String filetype;
    /** URL associated with a linked attachment.
     * @return the current value
     * @param linkedUrl the value to set
     */
    @JsonProperty("linked_url")
    private String linkedUrl;
    /** The Planning Center attachment type.
     * @return the current value
     * @param pcoType the value to set
     */
    @JsonProperty("pco_type")
    private String pcoType;
    /** The remote link for the attachment.
     * @return the current value
     * @param remoteLink the value to set
     */
    @JsonProperty("remote_link")
    private String remoteLink;
    /** The URL of the thumbnail.
     * @return the current value
     * @param thumbnailUrl the value to set
     */
    @JsonProperty("thumbnail_url")
    private String thumbnailUrl;
    /** URL returned for the attachment.
     * @return the current value
     * @param url the value to set
     */
    private String url;
    /** Whether MP3 downloads are allowed.
     * @return the current value
     * @param allowMp3Download the value to set
     */
    @JsonProperty("allow_mp3_download")
    private boolean allowMp3Download;
    /** Whether web streaming is allowed.
     * @return the current value
     * @param webStreamable the value to set
     */
    @JsonProperty("web_streamable")
    private boolean webStreamable;
    /** Whether the attachment can be downloaded.
     * @return the current value
     * @param downloadable the value to set
     */
    private boolean downloadable;
    /** Whether the attachment can be transposed.
     * @return the current value
     * @param transposable the value to set
     */
    private boolean transposable;
    /** Whether the attachment can be streamed.
     * @return the current value
     * @param streamable the value to set
     */
    private boolean streamable;
    /** Whether a preview is available.
     * @return the current value
     * @param hasPreview the value to set
     */
    @JsonProperty("has_preview")
    private boolean hasPreview;
    /**
     * Planning Center file UUID obtained from a prior file upload. The API
     * requires it when creating a file attachment and returns it only when
     * requested as a sparse field.
     * @return file upload UUID, or null when omitted
     * @param fileUploadIdentifier file UUID to store in this model
     */
    @JsonProperty("file_upload_identifier")
    private String fileUploadIdentifier;

    /** Resource to which this attachment belongs, when supplied in the response.
     * @return the current value
     * @param attachable the value to set
     */
    @Relationship("attachable")
    private Attachable attachable;
    /** Attachment types associated with the attachment, when supplied in the response.
     * @return the current value
     * @param attachmentTypes the value to set
     */
    @Relationship("attachment_types")
    private List<AttachmentType> attachmentTypes;
    /** Person who created the attachment, when supplied in the response.
     * @return the current value
     * @param createdBy the value to set
     */
    @Relationship("created_by")
    private Person createdBy;
    /** The {@code administrator} relationship, when supplied in the response.
     * @return the current value
     * @param administrator the value to set
     */
    @Relationship("administrator")
    private Person administrator;
    /** Person who last updated the attachment, when supplied in the response.
     * @return the current value
     * @param updatedBy the value to set
     */
    @Relationship("updated_by")
    private Person updatedBy;

}
