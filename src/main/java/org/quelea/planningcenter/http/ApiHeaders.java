package org.quelea.planningcenter.http;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Immutable, case-insensitive HTTP response headers. */
public final class ApiHeaders {
    private final Map<String, List<String>> values;

    /**
     * Copies response headers.
     * @param values header names and values
     */
    public ApiHeaders(Map<String, List<String>> values) {
        TreeMap<String, List<String>> copy = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        values.forEach((name, entries) -> copy.put(name, List.copyOf(entries)));
        this.values = Collections.unmodifiableMap(copy);
    }

    /**
     * Returns the first value for a header.
     * @param name header name, case-insensitive
     * @return first value, or null if absent
     */
    public String get(String name) {
        List<String> found = values.get(name);
        return found == null || found.isEmpty() ? null : found.get(0);
    }

    ApiHeaders without(String... names) {
        TreeMap<String, List<String>> copy = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        copy.putAll(values);
        for (String name : names) copy.remove(name);
        return new ApiHeaders(copy);
    }

    /** Returns immutable header map.
     * @return immutable header map */
    public Map<String, List<String>> toMap() { return values; }
}
