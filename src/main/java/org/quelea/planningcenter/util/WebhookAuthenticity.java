package org.quelea.planningcenter.util;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Objects;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/** Verifies the X-PCO-Webhooks-Authenticity header against the original request bytes. */
public final class WebhookAuthenticity {
    private WebhookAuthenticity() { }

    /**
     * Checks the authenticity header using HMAC-SHA256 and the original request
     * body bytes. The secret is encoded as UTF-8 before computing the digest.
     * Use the received bytes before parsing or re-encoding the JSON, since even
     * a whitespace change alters the signature.
     *
     * @param secret webhook signing secret
     * @param body exact request body bytes
     * @param signature value of the {@code X-PCO-Webhooks-Authenticity} header,
     *        expected as a 64-character hexadecimal digest
     * @return {@code true} if the digest matches; {@code false} for a mismatch,
     *         empty secret, missing signature, or malformed digest
     * @throws NullPointerException if {@code secret} or {@code body} is null
     * @throws IllegalStateException if HMAC-SHA256 cannot be initialized
     */
    public static boolean verify(String secret, byte[] body, String signature) {
        Objects.requireNonNull(secret, "secret");
        Objects.requireNonNull(body, "body");
        if (secret.isEmpty() || signature == null || signature.length() != 64) return false;
        byte[] supplied = new byte[32];
        for (int i = 0; i < supplied.length; i++) {
            int high = Character.digit(signature.charAt(i * 2), 16);
            int low = Character.digit(signature.charAt(i * 2 + 1), 16);
            if (high < 0 || low < 0) return false;
            supplied[i] = (byte) ((high << 4) | low);
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return MessageDigest.isEqual(mac.doFinal(body), supplied);
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException("HMAC-SHA256 unavailable", ex);
        }
    }
}
