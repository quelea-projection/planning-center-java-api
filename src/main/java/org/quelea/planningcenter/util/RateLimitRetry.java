package org.quelea.planningcenter.util;

import retrofit2.Call;
import retrofit2.Response;
import java.io.IOException;

/** Explicitly retries a GET when the server returns 429 and a valid Retry-After header. */
public final class RateLimitRetry {
    private RateLimitRetry() { }

    /** maxRetries is the number of additional requests, not the total number of attempts. */
    public static <T> Response<T> execute(Call<T> request, int maxRetries) throws IOException {
        if (maxRetries < 0) throw new IllegalArgumentException("maxRetries must not be negative");
        if (!"GET".equals(request.request().method())) throw new IllegalArgumentException("Only GET requests can be retried");
        for (int attempt = 0; ; attempt++) {
            Response<T> response = request.clone().execute();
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
