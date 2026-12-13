package org.quelea.planningcenter.http;

/**
 * A completed HTTP response with either a decoded body or a raw error body.
 * @param <T> decoded body type
 */
public final class ApiResponse<T> implements AutoCloseable {
    private final T body;
    private final ApiResponseBody errorBody;
    private final ApiHeaders headers;
    private final ApiRawResponse raw;

    ApiResponse(T body, ApiResponseBody errorBody, ApiHeaders headers, ApiRawResponse raw) {
        this.body=body; this.errorBody=errorBody; this.headers=headers; this.raw=raw;
    }

    /** Returns HTTP status code.
     * @return HTTP status code */
    public int code() { return raw.code(); }
    /** Returns whether status is in the 2xx range.
     * @return whether status is in the 2xx range */
    public boolean isSuccessful() { return code() >= 200 && code() < 300; }
    /** Returns decoded successful body, or null.
     * @return decoded successful body, or null */
    public T body() { return body; }
    /** Returns raw error body for an unsuccessful response, or null.
     * @return raw error body for an unsuccessful response, or null */
    public ApiResponseBody errorBody() { return errorBody; }
    /** Returns response headers.
     * @return response headers */
    public ApiHeaders headers() { return headers; }
    /** Returns request and status metadata.
     * @return request and status metadata */
    public ApiRawResponse raw() { return raw; }
    /** Closes a raw response body when present. */
    @Override public void close() {
        if (body instanceof ApiResponseBody) ((ApiResponseBody) body).close();
        if (errorBody != null) errorBody.close();
    }
}
