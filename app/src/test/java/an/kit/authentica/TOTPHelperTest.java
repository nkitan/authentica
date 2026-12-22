package an.kit.authentica;

import static org.junit.Assert.assertEquals;

import java.nio.charset.StandardCharsets;
import org.junit.Test;

/**
 * Verifies TOTPHelper against official RFC 6238 Appendix B test vectors.
 */
public class TOTPHelperTest {
    private static final byte[] SECRET_SHA1 =
            "12345678901234567890".getBytes(StandardCharsets.US_ASCII);

    @Test
    public void matchesRfc6238Sha1Vectors() {
        assertEquals("94287082", TOTPHelper.generateAt(SECRET_SHA1, 59L, 8, 30, TOTPHelper.SHA1));
        assertEquals("07081804", TOTPHelper.generateAt(SECRET_SHA1, 1111111109L, 8, 30, TOTPHelper.SHA1));
        assertEquals("14050471", TOTPHelper.generateAt(SECRET_SHA1, 1111111111L, 8, 30, TOTPHelper.SHA1));
        assertEquals("89005924", TOTPHelper.generateAt(SECRET_SHA1, 1234567890L, 8, 30, TOTPHelper.SHA1));
        assertEquals("69279037", TOTPHelper.generateAt(SECRET_SHA1, 2000000000L, 8, 30, TOTPHelper.SHA1));
    }

    @Test
    public void generatesSixDigitCodeAndCountdown() {
        String code = TOTPHelper.generateAt(SECRET_SHA1, 59L, 6, 30, TOTPHelper.SHA1);
        assertEquals("287082", code);
        assertEquals(1, TOTPHelper.remainingSeconds(59L, 30));
        assertEquals(30, TOTPHelper.remainingSeconds(60L, 30));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsEmptySecret() {
        TOTPHelper.generateAt(new byte[0], 59L, 6, 30, TOTPHelper.SHA1);
    }
}
