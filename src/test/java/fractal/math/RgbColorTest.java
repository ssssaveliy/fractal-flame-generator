package fractal.math;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class RgbColorTest {

    private static final double NEGATIVE = -0.2;
    private static final double ABOVE_ONE = 1.4;
    private static final double ZERO = 0.0;
    private static final double ONE = 1.0;

    private static final double MID_1 = 0.2;
    private static final double MID_2 = 0.6;
    private static final double EXPECTED_BLEND = 0.4;

    @Test
    void constructor_whenValuesBelowZero_clampsToZero() {
        RgbColor color = new RgbColor(NEGATIVE, NEGATIVE, NEGATIVE);

        assertEquals(ZERO, color.red());
    }

    @Test
    void constructor_whenValuesAboveOne_clampsToOne() {
        RgbColor color = new RgbColor(ABOVE_ONE, ABOVE_ONE, ABOVE_ONE);

        assertEquals(ONE, color.red());
    }

    @Test
    void constructor_whenValuesInRange_keepsOriginal() {
        RgbColor color = new RgbColor(MID_1, MID_1, MID_1);

        assertEquals(MID_1, color.red());
    }

    @Test
    void blendHalf_whenBlendingTwoColors_returnsAverage() {
        RgbColor first = new RgbColor(MID_1, MID_1, MID_1);
        RgbColor second = new RgbColor(MID_2, MID_2, MID_2);

        RgbColor blended = first.blendHalf(second);

        assertEquals(EXPECTED_BLEND, blended.red());
    }
}
