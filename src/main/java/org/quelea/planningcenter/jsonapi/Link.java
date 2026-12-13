package org.quelea.planningcenter.jsonapi;

import com.fasterxml.jackson.databind.JsonNode;

/** A JSON:API link, including any associated metadata. */
public final class Link {
    private final String href;
    private final JsonNode meta;

    /**
     * Creates a link.
     * @param href link target, possibly relative
     * @param meta optional link metadata
     */
    public Link(String href, JsonNode meta) {
        this.href = href;
        this.meta = meta;
    }

    /** Returns the link target.
     * @return the link target, or null when absent
     */
    public String getHref() { return href; }

    /** Returns the link metadata.
     * @return the link metadata, or null when absent
     */
    public JsonNode getMeta() { return meta; }
}
