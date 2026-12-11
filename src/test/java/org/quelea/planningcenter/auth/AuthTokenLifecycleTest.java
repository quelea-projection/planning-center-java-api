package org.quelea.planningcenter.auth;

import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import static org.junit.jupiter.api.Assertions.*;

class AuthTokenLifecycleTest {
    static RefreshToken token(String access, String refresh, long expires) {
        RefreshToken token = new RefreshToken(refresh);
        token.setAccessToken(access); token.setCreatedAt(Instant.now().getEpochSecond()); token.setExpiresInSeconds(expires);
        return token;
    }
    @Test void validTokenDoesNotRefresh() {
        AtomicInteger calls = new AtomicInteger();
        TokenClient client = new TokenClient() { @Override public RefreshToken getNewRefreshToken(ClientDetails d, RefreshToken t) { calls.incrementAndGet(); return token("new", "next", 7200); } };
        AuthToken auth = new AuthToken(new ClientDetails("id", "secret"), token("old", "refresh", 7200), null, client);
        assertEquals("old", auth.getCurrentAccessToken().get()); assertEquals(0, calls.get());
    }
    @Test void concurrentCallersShareOneRefreshAndNotifyUpdater() throws Exception {
        AtomicInteger calls = new AtomicInteger(); AtomicReference<String> saved = new AtomicReference<>();
        TokenClient client = new TokenClient() { @Override public RefreshToken getNewRefreshToken(ClientDetails d, RefreshToken t) { calls.incrementAndGet(); return token("new", "next", 7200); } };
        AuthToken auth = new AuthToken(new ClientDetails("id", "secret"), token("old", "refresh", 0), saved::set, client);
        ExecutorService pool = Executors.newFixedThreadPool(8);
        try {
            CountDownLatch start = new CountDownLatch(1);
            java.util.List<Future<String>> results = new java.util.ArrayList<>();
            for (int i = 0; i < 8; i++) results.add(pool.submit(() -> { start.await(); return auth.getCurrentAccessToken().get(); }));
            start.countDown();
            for (Future<String> result : results) assertEquals("new", result.get(5, TimeUnit.SECONDS));
            assertEquals(1, calls.get()); assertEquals("next", saved.get()); assertEquals("next", auth.getCurrentRefreshToken());
        } finally { pool.shutdownNow(); }
    }
    @Test void failedRefreshKeepsPreviousRefreshToken() {
        TokenClient client = new TokenClient() { @Override public RefreshToken getNewRefreshToken(ClientDetails d, RefreshToken t) { throw new java.io.UncheckedIOException(new java.io.IOException("failed")); } };
        AuthToken auth = new AuthToken(new ClientDetails("id", "secret"), token("old", "original", 0), null, client);
        assertThrows(java.io.UncheckedIOException.class, auth::getCurrentAccessToken);
        assertEquals("original", auth.getCurrentRefreshToken());
    }
}
