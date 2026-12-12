package org.quelea.planningcenter.model.services;

/** A Services resource that can be assigned to an item. */
public interface ItemAssignable {
    /**
     * Returns the JSON:API identifier of this assignable resource.
     *
     * @return resource identifier, or {@code null} if none has been assigned
     */
    String getId();
}
