package org.quelea.planningcenter.util;

import org.quelea.planningcenter.http.ApiCall;
import org.quelea.planningcenter.http.ApiResponse;
import java.io.IOException;

/** Explicitly retries a GET when the server returns 429 and a valid Retry-After header. */
public final class RateLimitRetry {
    private RateLimitRetry() { }

    /**
     * Executes a GET call and retries HTTP 429 responses when the server supplies
     * a valid integer {@code Retry-After} delay in seconds.
     *
     * <p>{@code maxRetries} counts additional attempts, so zero performs one
     * request. Each attempt executes a clone; the supplied call is not executed
     * by this method. Waiting is synchronous and blocks the calling thread.
     * Responses with other status codes, missing or invalid retry delays, and
     * exhausted retries are returned to the caller. HTTP-date retry headers and
     * transport errors are not retried.
     *
     * <p>Error bodies of responses discarded for a retry are closed. The caller
     * owns the returned response and must close its error body or any streaming
     * response body when finished.
     *
     * @param <T> the converted response body type
     * @param request the GET call to clone and execute
     * @param maxRetries maximum number of additional attempts
     * @return the final response, including a 429 that could not be retried
     * @throws IllegalArgumentException if the call is not a GET or the retry count is negative
     * @throws NullPointerException if {@code request} is null
     * @throws IOException if execution fails or the retry wait is interrupted;
     *         interruption also restores the thread's interrupted status
     */
    public static <T> ApiResponse<T> execute(ApiCall<T> request, int maxRetries) throws IOException {
        if (maxRetries < 0) throw new IllegalArgumentException("maxRetries must not be negative");
        if (!"GET".equals(request.request().method())) throw new IllegalArgumentException("Only GET requests can be retried");
        for (int attempt = 0; ; attempt++) {
            ApiResponse<T> response = request.clone().execute();
            if (response.code() != 429 || attempt >= maxRetries) return response;
            String header = response.headers().get("Retry-After");
            long seconds;
            try {
                if (header == null || !header.matches("[0-9]+")) return response;
                seconds = Long.parseLong(header);
                if (seconds > Long.MAX_VALUE / 1000) return response;
            } catch (NumberFormatException ex) {
                return response;
            }
            if (response.errorBody() != null) response.errorBody().close();
            try {
                Thread.sleep(seconds * 1000);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                throw new IOException("Interrupted while waiting to retry", ex);
            }
        }
    }
}
