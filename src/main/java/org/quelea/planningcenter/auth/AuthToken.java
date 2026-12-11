package org.quelea.planningcenter.auth;

import java.util.Optional;

public class AuthToken {

    private final TokenClient tokenClient;
    private final ClientDetails clientDetails;
    private RefreshToken token;
    private RefreshTokenUpdater refreshTokenUpdater;

    public AuthToken(ClientDetails clientDetails, RefreshToken token) {
        this(clientDetails, token, null, new TokenClient());
    }

    public AuthToken(ClientDetails clientDetails, RefreshToken token, RefreshTokenUpdater updater) {
        this(clientDetails, token, updater, new TokenClient());
    }

    AuthToken(ClientDetails clientDetails, RefreshToken token, RefreshTokenUpdater updater, TokenClient tokenClient) {
        this.clientDetails = clientDetails;
        this.token = token;
        this.refreshTokenUpdater = updater;
        this.tokenClient = tokenClient;
    }

    public AuthToken(ClientDetails clientDetails, String refreshToken) {
        this(clientDetails, new RefreshToken(refreshToken));
    }

    public AuthToken withRefreshTokenUpdater(RefreshTokenUpdater updater) {
        return new AuthToken(clientDetails, token, updater, tokenClient);
    }

    public synchronized Optional<String> getCurrentAccessToken() {
        if (!token.toAccessToken().isTokenValid()) {
            token = tokenClient.getNewRefreshToken(clientDetails, token);
            if (refreshTokenUpdater != null && token.getRefreshToken()!=null) {
                refreshTokenUpdater.tokenUpdated(token.getRefreshToken());
            }
        }
        return Optional.ofNullable(token.getAccessToken());
    }

    public synchronized String getCurrentRefreshToken() {
        return token.getRefreshToken();
    }


}
