package fractal.variation;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VariationTypeTest {

    private static final String LINEAR_NAME = "linear";
    private static final String LINEAR_NAME_UPPER = "LINEAR";
    private static final String UNKNOWN_NAME = "unknown";

    @Test
    void fromName_whenValidName_returnsEnum() {
        VariationType type = VariationType.fromName(LINEAR_NAME);

        assertEquals(VariationType.LINEAR, type);
    }

    @Test
    void fromName_whenDifferentCase_returnsEnum() {
        VariationType type = VariationType.fromName(LINEAR_NAME_UPPER);

        assertEquals(VariationType.LINEAR, type);
    }

    @Test
    void fromName_whenUnknownName_throws() {
        assertThrows(IllegalArgumentException.class, () -> VariationType.fromName(UNKNOWN_NAME));
    }
}
