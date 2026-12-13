package org.quelea.planningcenter.auth;

import org.junit.jupiter.api.Test;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class OAuthFlowTest {
    @Test void verifierMatchesChallengeAndInvalidStateIsRejected() throws Exception {
        int port; try (ServerSocket socket = new ServerSocket(0)) { port = socket.getLocalPort(); }
        AtomicReference<String> verifier = new AtomicReference<>(); AtomicReference<String> code = new AtomicReference<>();
        TokenClient tokenClient = new TokenClient() { @Override public RefreshToken getNewRefreshToken(ClientDetails c, String r, String v, String proof) { code.set(v); verifier.set(proof); return AuthTokenLifecycleTest.token("access", "refresh", 7200); } };
        OAuthRedirectFlow flow = OAuthRedirectFlow.builder().clientDetails(new ClientDetails("id", "secret"))
            .redirect("http://127.0.0.1:" + port + "/callback").tokenClient(tokenClient).build();
        ExecutorService executor = Executors.newSingleThreadExecutor();
        AtomicReference<Future<int[]>> browser = new AtomicReference<>(); AtomicReference<URI> url = new AtomicReference<>();
        try {
            Optional<AuthToken> result = flow.listenLocally(Duration.ofSeconds(5), link -> {
                url.set(URI.create(link)); String state = TestUrls.queryParameter(url.get(), "state");
                browser.set(executor.submit(() -> {
                    int bad = ((HttpURLConnection)new URL("http://127.0.0.1:" + port + "/callback?code=wrong&state=bad").openConnection()).getResponseCode();
                    int good = ((HttpURLConnection)new URL("http://127.0.0.1:" + port + "/callback?code=good&state=" + state).openConnection()).getResponseCode();
                    return new int[]{bad, good};
                }));
            });
            assertArrayEquals(new int[]{400, 200}, browser.get().get(5, TimeUnit.SECONDS));
            assertEquals("access", result.get().getCurrentAccessToken().get()); assertEquals("good", code.get());
            assertEquals("S256", TestUrls.queryParameter(url.get(), "code_challenge_method"));
            String challenge = Base64.getUrlEncoder().withoutPadding().encodeToString(MessageDigest.getInstance("SHA-256").digest(verifier.get().getBytes(StandardCharsets.US_ASCII)));
            assertEquals(challenge, TestUrls.queryParameter(url.get(), "code_challenge"));
        } finally { executor.shutdownNow(); }
    }
    @Test void callbackTimesOutWithoutRequest() throws Exception {
        int port; try (ServerSocket socket = new ServerSocket(0)) { port = socket.getLocalPort(); }
        assertFalse(new LocalCodeServer(port).getCode(Duration.ofMillis(100), null, "state", "/callback").isPresent());
    }
}
