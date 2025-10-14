import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class LeagueTest {

    @Test
    void testSafeSleep() {
        // Test that safeSleep doesn't throw exceptions
        assertDoesNotThrow(() -> League.safeSleep());
    }

    @Test
    void testDorsalOutOfRangeException() {
        // Test the custom exception we created earlier
        DorsalOutOfRangeException exception = new DorsalOutOfRangeException(150);

        assertEquals("Dorsal number 150 is out of range (0-100)", exception.getMessage());
    }

    @Test
    void testDorsalValidationBoundaries() {
        // Test dorsal validation boundaries
        DorsalOutOfRangeException belowRange = new DorsalOutOfRangeException(-1);
        DorsalOutOfRangeException aboveRange = new DorsalOutOfRangeException(101);

        assertTrue(belowRange.getMessage().contains("-1"));
        assertTrue(aboveRange.getMessage().contains("101"));
    }
}
