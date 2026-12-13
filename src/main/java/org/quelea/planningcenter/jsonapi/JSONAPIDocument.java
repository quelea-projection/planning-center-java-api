package org.quelea.planningcenter.jsonapi;

import com.fasterxml.jackson.databind.JsonNode;

/** A JSON:API response document and its top-level metadata and links.
 * @param <T> single-resource or collection data type
 */
public final class JSONAPIDocument<T> {
    private final T data;
    private final Links links;
    private final JsonNode meta;
    private final JsonNode errors;
    private final JsonNode jsonapi;
    private final JsonNode raw;

    /**
     * Creates a document.
     * @param data resource data; may be null
     * @param links optional top-level links
     * @param meta optional metadata
     * @param errors optional JSON:API errors
     * @param jsonapi optional JSON:API version information
     */
    public JSONAPIDocument(T data, Links links, JsonNode meta, JsonNode errors, JsonNode jsonapi) {
        this(data, links, meta, errors, jsonapi, null);
    }

    /**
     * Creates a document with its original JSON tree.
     * @param data resource data; may be null
     * @param links optional top-level links
     * @param meta optional metadata
     * @param errors optional JSON:API errors
     * @param jsonapi optional JSON:API version information
     * @param raw original document, including relationship links and metadata
     */
    public JSONAPIDocument(T data, Links links, JsonNode meta, JsonNode errors, JsonNode jsonapi, JsonNode raw) {
        this.data = data;
        this.links = links;
        this.meta = meta;
        this.errors = errors;
        this.jsonapi = jsonapi;
        this.raw = raw;
    }

    /** Returns the primary data.
     * @return primary data, or null if absent or explicitly null
     */
    public T get() { return data; }
    /** Returns the top-level links.
     * @return top-level links, or null if absent
     */
    public Links getLinks() { return links; }
    /** Returns the top-level metadata.
     * @return top-level metadata, or null if absent
     */
    public JsonNode getMeta() { return meta; }
    /** Returns the top-level errors.
     * @return top-level errors, or null if absent
     */
    public JsonNode getErrors() { return errors; }
    /** Returns the JSON:API version information.
     * @return JSON:API version information, or null if absent
     */
    public JsonNode getJsonapi() { return jsonapi; }
    /** Returns the original JSON document, including relationship metadata.
     * @return original JSON tree, or null when not supplied
     */
    public JsonNode getRaw() { return raw; }
}
