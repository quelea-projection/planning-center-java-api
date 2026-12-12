package org.quelea.planningcenter.util;

import lombok.experimental.UtilityClass;
import retrofit2.Retrofit;
import java.util.Objects;

/** Helpers for deriving Retrofit clients with a different base path. */
@UtilityClass
public class RetrofitUtil {

    /**
     * Creates a Retrofit client whose base URL resolves {@code toAppend} against
     * the supplied client's base URL. The original client is not modified; its
     * call factory, converters and other configuration are retained.
     *
     * <p>This uses URL reference resolution, rather than treating the argument
     * as a single encoded path segment. The resulting base URL must end in a
     * slash, as required by Retrofit.
     *
     * @param retrofit the client to copy
     * @param toAppend the URL reference to resolve against its base URL
     * @return a client using the resolved base URL
     * @throws NullPointerException if either argument is null or the reference cannot be resolved
     * @throws IllegalArgumentException if the resulting URL is not a valid Retrofit base URL
     */
    public Retrofit appendPath(Retrofit retrofit, String toAppend) {
        return retrofit.newBuilder()
                .baseUrl(Objects.requireNonNull(retrofit.baseUrl().newBuilder(toAppend)).build())
                .build();
    }

}
