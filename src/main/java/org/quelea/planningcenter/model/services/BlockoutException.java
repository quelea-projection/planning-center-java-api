package org.quelea.planningcenter.model.services;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.quelea.planningcenter.jsonapi.annotations.Relationship;
import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;
/**
 * An exception associated with a scheduling blockout.
 *
 * @see <a href="https://api.planningcenteronline.com/docs/apps/services/versions/2018-11-01/vertices/blockout_exception">Services BlockoutException reference</a>
 */
@Data @EqualsAndHashCode(callSuper = true) @Type("BlockoutException")
public class BlockoutException extends BaseModel {

    /** Creates an empty BlockoutException instance. */
    public BlockoutException() { }
    /** When the resource was created.
     * @return the current value
     * @param createdAt the value to set
     */
    @JsonProperty("created_at") private String createdAt;
    /** The date or time reported for this resource.
     * @return the current value
     * @param date the value to set
     */
    private String date;
    /** When the resource was last updated.
     * @return the current value
     * @param updatedAt the value to set
     */
    @JsonProperty("updated_at") private String updatedAt;
    /** The related blockout, when supplied in the response.
     * @return the current value
     * @param blockout the value to set
     */
    @Relationship("blockout") private Blockout blockout;
}
