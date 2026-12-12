package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/** OAuth token introspection response; timestamps are Unix epoch seconds. */
@Data
public class TokenIntrospection {
    /**
     * Whether the token is active.
     * @return Whether the token is active.
     * @param active Whether the token is active.
     */
    private boolean active;
    /**
     * OAuth scopes associated with the token.
     * @return OAuth scopes associated with the token.
     * @param scope OAuth scopes associated with the token.
     */
    private String scope;
    /**
     * Client ID associated with the token.
     * @return Client ID associated with the token.
     * @param clientId Client ID associated with the token.
     */
    @JsonProperty("client_id") private String clientId;
    /**
     * OAuth token type.
     * @return OAuth token type.
     * @param tokenType OAuth token type.
     */
    @JsonProperty("token_type") private String tokenType;
    /**
     * Expiration time as seconds since the Unix epoch, if supplied.
     * @return Expiration time as seconds since the Unix epoch, if supplied.
     * @param expiresAt Expiration time as seconds since the Unix epoch, if supplied.
     */
    @JsonProperty("exp") private Long expiresAt;
    /**
     * Issue time as seconds since the Unix epoch, if supplied.
     * @return Issue time as seconds since the Unix epoch, if supplied.
     * @param issuedAt Issue time as seconds since the Unix epoch, if supplied.
     */
    @JsonProperty("iat") private Long issuedAt;

    /** Creates an empty introspection response. */
    public TokenIntrospection() { }

    /**
     * Checks whether another value supports equality with this response.
     * @param other value to compare
     * @return whether the value is an introspection response
     */
    protected boolean canEqual(Object other) {
        return other instanceof TokenIntrospection;
    }
}
