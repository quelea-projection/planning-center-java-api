package org.quelea.planningcenter.jsonapi;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Named JSON:API links, including pagination links. */
public final class Links {
    private final Map<String, Link> values;

    /**
     * Creates an immutable view of named links.
     * @param values named links to copy
     */
    public Links(Map<String, Link> values) {
        this.values = Collections.unmodifiableMap(new LinkedHashMap<>(values));
    }

    /**
     * Retrieves a link by its JSON:API name.
     * @param name link name
     * @return the link, or null when absent
     */
    public Link get(String name) { return values.get(name); }

    /** Returns the next-page link.
     * @return the next-page link, or null when absent
     */
    public Link getNext() { return get("next"); }

    /** Returns all named links.
     * @return immutable map of links
     */
    public Map<String, Link> asMap() { return values; }
}
