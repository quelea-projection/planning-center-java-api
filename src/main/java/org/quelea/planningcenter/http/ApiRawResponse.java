package org.quelea.planningcenter.http;

/** Transport metadata for a completed HTTP request. */
public final class ApiRawResponse {
    private final ApiRequest request;
    private final int code;

    ApiRawResponse(ApiRequest request, int code) { this.request=request; this.code=code; }

    /** Returns request that produced this response.
     * @return request that produced this response */
    public ApiRequest request() { return request; }
    /** Returns HTTP status code.
     * @return HTTP status code */
    public int code() { return code; }
}
