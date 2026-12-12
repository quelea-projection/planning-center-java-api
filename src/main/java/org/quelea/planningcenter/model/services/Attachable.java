package org.quelea.planningcenter.model.services;

/** A Services resource to which an attachment belongs. */
public interface Attachable {
    /**
     * Returns the JSON:API identifier of the resource holding the attachment.
     *
     * @return resource identifier, or {@code null} if none has been assigned
     */
    String getId();
}
