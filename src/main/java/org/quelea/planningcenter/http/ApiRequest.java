package org.quelea.planningcenter.http;

import java.util.Objects;

/** An immutable request prepared for execution. */
public final class ApiRequest {
    private final String method;
    private final ApiUrl url;
    private final ApiRequestBody body;

    /**
     * Creates a request description.
     * @param method HTTP method
     * @param url absolute HTTP URL
     * @param body optional request body
     */
    public ApiRequest(String method, ApiUrl url, ApiRequestBody body) {
        this.method = Objects.requireNonNull(method, "method");
        this.url = Objects.requireNonNull(url, "url");
        this.body = body;
    }

    /** Returns HTTP method.
     * @return HTTP method */
    public String method() { return method; }
    /** Returns target URL.
     * @return target URL */
    public ApiUrl url() { return url; }
    /** Returns body, or null.
     * @return body, or null */
    public ApiRequestBody body() { return body; }
}
