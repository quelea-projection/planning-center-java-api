package org.quelea.planningcenter.auth;

/** Presents an OAuth authorization URL to the user. */
public interface RedirectUrlCallback {

    /** Presents the authorization URL.
     * @param url authorization URL to open in a browser */
    void browseToUrl(String url);
}
