package org.quelea.planningcenter.auth;

import java.util.Optional;

/**
 * OAuth access and refresh-token state for an application and user.
 * Expired access tokens are refreshed on demand. Register a
 * {@link RefreshTokenUpdater} to persist rotated refresh tokens securely.
 */
public class AuthToken {

    private final TokenClient tokenClient;
    private final ClientDetails clientDetails;
    private RefreshToken token;
    private RefreshTokenUpdater refreshTokenUpdater;

    /** Creates an OAuth token holder.
     * @param clientDetails OAuth application credentials
     * @param token current token response */
    public AuthToken(ClientDetails clientDetails, RefreshToken token) {
        this(clientDetails, token, null, new TokenClient());
    }

    /** Creates an OAuth token holder with a refresh-token updater.
     * @param clientDetails OAuth application credentials
     * @param token current token response
     * @param updater callback to persist rotated refresh tokens, or null */
    public AuthToken(ClientDetails clientDetails, RefreshToken token, RefreshTokenUpdater updater) {
        this(clientDetails, token, updater, new TokenClient());
    }

    AuthToken(ClientDetails clientDetails, RefreshToken token, RefreshTokenUpdater updater, TokenClient tokenClient) {
        this.clientDetails = clientDetails;
        this.token = token;
        this.refreshTokenUpdater = updater;
        this.tokenClient = tokenClient;
    }

    /** Creates an OAuth token holder from a stored refresh token.
     * @param clientDetails OAuth application credentials
     * @param refreshToken previously stored refresh token */
    public AuthToken(ClientDetails clientDetails, String refreshToken) {
        this(clientDetails, new RefreshToken(refreshToken));
    }

    /**
     * Returns a separate token holder with the same current state and a new updater.
     * @param updater callback invoked when a refresh token is rotated
     * @return a new token holder
     */
    public AuthToken withRefreshTokenUpdater(RefreshTokenUpdater updater) {
        return new AuthToken(clientDetails, token, updater, tokenClient);
    }

    /**
     * Returns the current access token, refreshing it when it is near expiry.
     * Refresh and callback failures propagate to the caller.
     * @return access token, or empty if the current token has no access token
     * @throws java.io.UncheckedIOException if the token exchange fails
     */
    public synchronized Optional<String> getCurrentAccessToken() {
        if (!token.toAccessToken().isTokenValid()) {
            token = tokenClient.getNewRefreshToken(clientDetails, token);
            if (refreshTokenUpdater != null && token.getRefreshToken() != null) {
                refreshTokenUpdater.tokenUpdated(token.getRefreshToken());
            }
        }
        return Optional.ofNullable(token.getAccessToken());
    }

    /** Returns the current refresh token.
     * @return current refresh token, which may be null */
    public synchronized String getCurrentRefreshToken() {
        return token.getRefreshToken();
    }
}
