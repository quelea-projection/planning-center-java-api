package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/** OAuth token response containing a refresh token and access-token expiry data. */
@Data
public class RefreshToken {

    /**
     * Refresh token used to obtain replacement credentials; keep it secret.
     * @return Refresh token used to obtain replacement credentials; keep it secret.
     * @param refreshToken Refresh token used to obtain replacement credentials; keep it secret.
     */
    @JsonProperty("refresh_token")
    private String refreshToken;
    /**
     * Bearer token value associated with this response.
     * @return Bearer token value associated with this response.
     * @param accessToken Bearer token value associated with this response.
     */
    @JsonProperty("access_token")
    private String accessToken;
    /**
     * Access-token lifetime, in seconds.
     * @return Access-token lifetime, in seconds.
     * @param expiresInSeconds Access-token lifetime, in seconds.
     */
    @JsonProperty("expires_in")
    private long expiresInSeconds;
    /**
     * Access-token issue time as seconds since the Unix epoch.
     * @return Access-token issue time as seconds since the Unix epoch.
     * @param createdAt Access-token issue time as seconds since the Unix epoch.
     */
    @JsonProperty("created_at")
    private long createdAt;

    /** Creates an empty holder for deserialization or manual initialization. */
    public RefreshToken() { }

    /** Creates a holder from a stored refresh token; access-token details are initially absent.
     * @param refreshToken stored OAuth refresh token */
    public RefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    /**
     * Copies access-token information from this response.
     * @return access-token data copied from this response
     */
    public AccessToken toAccessToken() {
        AccessToken token = new AccessToken();
        token.setAccessToken(accessToken);
        token.setExpiresInSeconds(expiresInSeconds);
        token.setCreatedAt(createdAt);
        return token;
    }

    /**
     * Checks whether another value supports equality with this token response.
     * @param other value to compare
     * @return whether the value is a refresh-token response
     */
    protected boolean canEqual(Object other) {
        return other instanceof RefreshToken;
    }
}
