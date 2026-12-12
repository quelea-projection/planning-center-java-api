package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.Instant;

/** OAuth access-token value and its issue time and lifetime in seconds. */
@Data
public class AccessToken {

    /**
     * Bearer token value; keep it secret.
     * @return the bearer token
     * @param accessToken the bearer token
     */
    @JsonProperty("access_token")
    private String accessToken;
    /**
     * Token lifetime, in seconds.
     * @return the lifetime in seconds
     * @param expiresInSeconds the lifetime in seconds
     */
    @JsonProperty("expires_in")
    private long expiresInSeconds;
    /**
     * Issue time as seconds since the Unix epoch.
     * @return the issue time
     * @param createdAt the issue time
     */
    @JsonProperty("created_at")
    private long createdAt;

    /** Creates an empty token value for deserialization or manual initialization. */
    public AccessToken() { }

    /**
     * Checks whether another value supports equality with this token.
     * @param other value to compare
     * @return whether the value is an access token
     */
    protected boolean canEqual(Object other) {
        return other instanceof AccessToken;
    }

    /**
     * Checks expiry with a 30-second safety margin.
     * @return whether the token is still valid by its recorded timestamps
     */
    public boolean isTokenValid() {
        return Instant.ofEpochSecond(createdAt).plusSeconds(getExpiresInSeconds() - 30).isAfter(Instant.now());
    }
}
