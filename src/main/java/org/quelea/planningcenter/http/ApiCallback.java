package org.quelea.planningcenter.http;

/**
 * Receives the result of an asynchronous API call.
 * @param <T> decoded response body type
 */
public interface ApiCallback<T> {
    /**
     * Receives an HTTP response, including unsuccessful status codes.
     * @param call originating call
     * @param response received response
     */
    void onResponse(ApiCall<T> call, ApiResponse<T> response);

    /**
     * Receives a transport or decoding failure.
     * @param call originating call
     * @param failure failure encountered by the call
     */
    void onFailure(ApiCall<T> call, Throwable failure);
}
