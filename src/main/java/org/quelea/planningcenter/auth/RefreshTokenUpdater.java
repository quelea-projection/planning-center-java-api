package org.quelea.planningcenter.auth;

/** Persists a newly issued OAuth refresh token, preferably in secure storage. */
public interface RefreshTokenUpdater {

    /** Persists the replacement token.
     * @param token replacement refresh token; do not log or expose it */
    void tokenUpdated(String token);
}
