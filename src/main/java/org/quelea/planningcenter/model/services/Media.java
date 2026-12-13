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
 * A media resource available for use in Services plans.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/media">Services Media reference</a>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Media")
public class Media extends BaseModel implements Attachable {

    /** Creates an empty Media instance. */
    public Media() { }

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
    /** The associated themes.
     * @return the current value
     * @param themes the value to set
     */
    private String themes;
    /** The display title.
     * @return the current value
     * @param title the value to set
     */
    private String title;
    /** The thumbnail file name.
     * @return the current value
     * @param thumbnailFileName the value to set
     */
    @JsonProperty("thumbnail_file_name")
    private String thumbnailFileName;
    /** The thumbnail MIME content type.
     * @return the current value
     * @param thumbnailContentType the value to set
     */
    @JsonProperty("thumbnail_content_type")
    private String thumbnailContentType;
    /** The thumbnail file size.
     * @return the current value
     * @param thumbnailFileSize the value to set
     */
    @JsonProperty("thumbnail_file_size")
    private int thumbnailFileSize;
    /** When the thumbnail was updated.
     * @return the current value
     * @param thumbnailUpdatedAt the value to set
     */
    @JsonProperty("thumbnail_updated_at")
    private Instant thumbnailUpdatedAt;
    /** The preview file name.
     * @return the current value
     * @param previewFileName the value to set
     */
    @JsonProperty("preview_file_name")
    private String previewFileName;
    /** The preview MIME content type.
     * @return the current value
     * @param previewContentType the value to set
     */
    @JsonProperty("preview_content_type")
    private String previewContentType;
    /** The preview file size.
     * @return the current value
     * @param previewFileSize the value to set
     */
    @JsonProperty("preview_file_size")
    private int previewFileSize;
    /** When the preview was updated.
     * @return the current value
     * @param previewUpdatedAt the value to set
     */
    @JsonProperty("preview_updated_at")
    private Instant previewUpdatedAt;
    /** The length reported by the API.
     * @return the current value
     * @param length the value to set
     */
    private int length;
    /** The media type.
     * @return the current value
     * @param mediaType the value to set
     */
    @JsonProperty("media_type")
    private String mediaType;
    /** The display name of the media type.
     * @return the current value
     * @param mediaTypeName the value to set
     */
    @JsonProperty("media_type_name")
    private String mediaTypeName;
    /** The URL of the thumbnail.
     * @return the current value
     * @param thumbnailUrl the value to set
     */
    @JsonProperty("thumbnail_url")
    private String thumbnailUrl;
    /** The creator’s display name.
     * @return the current value
     * @param creatorName the value to set
     */
    @JsonProperty("creator_name")
    private String creatorName;
    /** The URL of the preview.
     * @return the current value
     * @param previewUrl the value to set
     */
    @JsonProperty("preview_url")
    private String previewUrl;
    /** The URL of the image.
     * @return the current value
     * @param imageUrl the value to set
     */
    @JsonProperty("image_url")
    private String imageUrl;

    /** The related attachments, when supplied in the response.
     * @return the current value
     * @param attachments the value to set
     */
    @Relationship("attachments")
    private List<Attachment> attachments;
}
