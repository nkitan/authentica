package an.kit.authentica;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * RFC 6238 Time-Based One-Time Password (TOTP) generator.
 * Pure Java with zero Android framework dependencies so it can be unit tested directly on the JVM.
 */
public final class TOTPHelper {
    public static final String SHA1 = "HmacSHA1";
    public static final String SHA256 = "HmacSHA256";
    public static final String SHA512 = "HmacSHA512";

    public static final int DEFAULT_DIGITS = 6;
    public static final int DEFAULT_PERIOD_SECONDS = 30;

    private TOTPHelper() {
    }

    private static byte[] generateHash(byte[] key, byte[] data, String algorithm)
            throws GeneralSecurityException {
        Mac mac = Mac.getInstance(algorithm);
        mac.init(new SecretKeySpec(key, algorithm));
        return mac.doFinal(data);
    }

    private static int computeHotp(byte[] key, long counter, String algorithm)
            throws GeneralSecurityException {
        byte[] data = ByteBuffer.allocate(8).putLong(counter).array();
        byte[] hash = generateHash(key, data, algorithm);
        int offset = hash[hash.length - 1] & 0x0F;

        return ((hash[offset] & 0x7F) << 24)
                | ((hash[offset + 1] & 0xFF) << 16)
                | ((hash[offset + 2] & 0xFF) << 8)
                | (hash[offset + 3] & 0xFF);
    }

    /**
     * Generates a zero-padded TOTP code for the specified epoch timestamp in seconds.
     */
    public static String generateAt(
            byte[] secret,
            long epochSeconds,
            int digits,
            int periodSeconds,
            String algorithm
    ) {
        if (secret == null || secret.length == 0) {
            throw new IllegalArgumentException("secret must not be empty");
        }
        if (digits < 6 || digits > 8) {
            throw new IllegalArgumentException("digits must be between 6 and 8");
        }
        if (periodSeconds <= 0) {
            throw new IllegalArgumentException("periodSeconds must be positive");
        }

        try {
            long step = Math.floorDiv(epochSeconds, periodSeconds);
            int binary = computeHotp(secret, step, algorithm);
            int modulus = (int) Math.pow(10, digits);
            int code = binary % modulus;
            return String.format(Locale.US, "%0" + digits + "d", code);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Failed to compute TOTP using " + algorithm, e);
        }
    }

    public static String generate(byte[] secret) {
        return generateAt(
                secret,
                System.currentTimeMillis() / 1000L,
                DEFAULT_DIGITS,
                DEFAULT_PERIOD_SECONDS,
                SHA1
        );
    }

    public static int remainingSeconds(long epochSeconds, int periodSeconds) {
        if (periodSeconds <= 0) {
            throw new IllegalArgumentException("periodSeconds must be positive");
        }
        long elapsed = Math.floorMod(epochSeconds, periodSeconds);
        return (int) (periodSeconds - elapsed);
    }
}
