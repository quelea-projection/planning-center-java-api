package org.quelea.planningcenter.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TokenIntrospection {
    private boolean active;
    private String scope;
    @JsonProperty("client_id") private String clientId;
    @JsonProperty("token_type") private String tokenType;
    @JsonProperty("exp") private Long expiresAt;
    @JsonProperty("iat") private Long issuedAt;
}
