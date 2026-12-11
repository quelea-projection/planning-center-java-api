package org.quelea.planningcenter.util;

import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

class WebhookAuthenticityTest {
    @Test void verifiesOriginalBytesAndRejectsInvalidSignatures() {
        byte[] body = "The quick brown fox jumps over the lazy dog".getBytes(StandardCharsets.UTF_8);
        String signature = "f7bc83f430538424b13298e6aa6fb143ef4d59a14946175997479dbc2d1a3cd8";
        assertTrue(WebhookAuthenticity.verify("key", body, signature));
        assertTrue(WebhookAuthenticity.verify("key", body, signature.toUpperCase(java.util.Locale.ROOT)));
        assertFalse(WebhookAuthenticity.verify("wrong", body, signature));
        assertFalse(WebhookAuthenticity.verify("key", "changed".getBytes(StandardCharsets.UTF_8), signature));
        assertFalse(WebhookAuthenticity.verify("key", body, null));
        assertFalse(WebhookAuthenticity.verify("key", body, "z" + signature.substring(1)));
        assertFalse(WebhookAuthenticity.verify("", body, signature));
    }
}
