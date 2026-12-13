package org.quelea.planningcenter.auth;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.time.Instant;
import java.util.TimeZone;
import static org.junit.jupiter.api.Assertions.*;

class RegressionTest {
    @Test void expirationIsIndependentOfLocalTimeZone() {
        TimeZone original = TimeZone.getDefault();
        try {
            TimeZone.setDefault(TimeZone.getTimeZone("Pacific/Auckland"));
            AccessToken token = new AccessToken();
            token.setCreatedAt(Instant.now().getEpochSecond());
            token.setExpiresInSeconds(7200);
            assertTrue(token.isTokenValid());
        } finally { TimeZone.setDefault(original); }
    }
    @Test void callbackParsesQueryAndVerifiesState() {
        assertEquals("a+b", LocalCodeServer.parseCode("GET /callback?state=xyz&code=a%2Bb HTTP/1.1", "xyz").get());
        assertFalse(LocalCodeServer.parseCode("GET /?code=abc&state=wrong HTTP/1.1", "xyz").isPresent());
        assertFalse(LocalCodeServer.parseCode("GET /?code=abc&code=other&state=xyz HTTP/1.1", "xyz").isPresent());
        assertFalse(LocalCodeServer.parseCode("GET /?error=denied HTTP/1.1", "xyz").isPresent());
    }
    @Test void authorizationUrlEncodesRedirectAndIncludesState() {
        OAuthRedirectFlow flow = OAuthRedirectFlow.builder().clientDetails(new ClientDetails("client", "secret"))
            .redirect("http://localhost:1234/callback?x=1&y=2").build();
        String url = flow.getBrowserRedirectUrl();
        assertTrue(url.contains("redirect_uri=http%3A%2F%2Flocalhost%3A1234%2Fcallback%3Fx%3D1%26y%3D2"));
        assertTrue(url.contains("&state="));
    }
    @Test void authorizationFlowBuilderUsesConfiguredBaseAndScope() {
        OAuthRedirectFlow flow = OAuthRedirectFlow.builder()
            .clientDetails(new ClientDetails("client", "secret"))
            .redirect("http://localhost:1234/callback")
            .base("https://example.org/planning-center/")
            .scope("people services")
            .build();
        URI url = URI.create(flow.getBrowserRedirectUrl());
        assertEquals("example.org", url.getHost());
        assertEquals("/planning-center/oauth/authorize", url.getRawPath());
        assertEquals("people services", TestUrls.queryParameter(url, "scope"));
    }
    @Test void rejectsFailedTokenResponse() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/token", exchange -> {
            byte[] body = "{\"error\":\"invalid_grant\"}".getBytes("UTF-8");
            exchange.sendResponseHeaders(400, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        try {
            TokenClient client = new TokenClient("http://127.0.0.1:" + server.getAddress().getPort() + "/token", HttpClient.newHttpClient());
            assertThrows(java.io.UncheckedIOException.class, () -> client.getNewRefreshToken(new ClientDetails("id", "secret"), new RefreshToken("old")));
        } finally { server.stop(0); }
    }
    @Test void authorizationStateIsFresh() {
        OAuthRedirectFlow flow = OAuthRedirectFlow.builder().clientDetails(new ClientDetails("id", "secret")).redirect("http://localhost:1234/").build();
        assertNotEquals(flow.getBrowserRedirectUrl(), flow.getBrowserRedirectUrl());
    }
    @Test void supportsMultipleOAuthScopesAndKeepsServicesDefault() {
        ClientDetails details = new ClientDetails("client", "secret");
        OAuthRedirectFlow normal = OAuthRedirectFlow.builder().clientDetails(details).redirect("http://localhost:1234/").build();
        OAuthRedirectFlow combined = OAuthRedirectFlow.builder().clientDetails(details).redirect("http://localhost:1234/").scope("services people check_ins").build();
        assertEquals("services", TestUrls.queryParameter(URI.create(normal.getBrowserRedirectUrl()), "scope"));
        assertEquals("services people check_ins", TestUrls.queryParameter(URI.create(combined.getBrowserRedirectUrl()), "scope"));
    }
}
