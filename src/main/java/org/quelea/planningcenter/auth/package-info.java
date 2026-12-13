/**
 * OAuth authorization, token refresh and token management.
 *
 * <p>{@link org.quelea.planningcenter.auth.OAuthRedirectFlow} supports a local
 * browser-based authorization-code flow with PKCE and state validation. Persist
 * refresh tokens securely via {@link org.quelea.planningcenter.auth.RefreshTokenUpdater}:
 * the server may rotate them during refresh. The client also accepts personal
 * access tokens for single-organization use.</p>
 *
 * <p>Token exchange, revocation and introspection requests contain credentials
 * in their bodies. The default OAuth HTTP clients do not follow redirects, so
 * credentials cannot be forwarded to a redirect target.</p>
 */
package org.quelea.planningcenter.auth;
