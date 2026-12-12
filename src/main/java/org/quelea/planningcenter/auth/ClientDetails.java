package org.quelea.planningcenter.auth;

import lombok.Builder;
import lombok.Data;

/** OAuth application client ID and client secret. Store the secret securely. */
@Data
@Builder
public class ClientDetails {

    /**
     * OAuth application's client ID.
     * @return OAuth application's client ID.
     * @param clientId OAuth application's client ID.
     */
    private String clientId;
    /**
     * OAuth application's client secret; keep it secure.
     * @return OAuth application's client secret; keep it secure.
     * @param clientSecret OAuth application's client secret; keep it secure.
     */
    private String clientSecret;

    /**
     * Creates OAuth application credentials.
     * @param clientId application client ID
     * @param clientSecret application client secret
     */
    public ClientDetails(String clientId, String clientSecret) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    /**
     * Begins constructing application credentials.
     * @return a new builder
     */
    public static ClientDetailsBuilder builder() {
        return new ClientDetailsBuilder();
    }

    /** Builds OAuth application credentials. */
    public static class ClientDetailsBuilder {
        ClientDetailsBuilder() { }

        /**
         * Creates the credentials from this builder's values.
         * @return application credentials
         */
        public ClientDetails build() {
            return new ClientDetails(this.clientId, this.clientSecret);
        }
    }

    /**
     * Checks whether another value supports equality with these credentials.
     * @param other value to compare
     * @return whether the value is a ClientDetails instance
     */
    protected boolean canEqual(Object other) {
        return other instanceof ClientDetails;
    }
}
