package fractal.math;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MathUtilsTest {

    private static final double NEGATIVE_VALUE = -0.5;
    private static final double ZERO_VALUE = 0.0;
    private static final double MID_VALUE = 0.5;
    private static final double ONE_VALUE = 1.0;
    private static final double ABOVE_ONE_VALUE = 1.5;

    @Test
    void clampUnit_whenValueIsNegative_returnsZero() {
        double result = MathUtils.clampUnit(NEGATIVE_VALUE);

        assertEquals(ZERO_VALUE, result);
    }

    @Test
    void clampUnit_whenValueIsZero_returnsZero() {
        double result = MathUtils.clampUnit(ZERO_VALUE);

        assertEquals(ZERO_VALUE, result);
    }

    @Test
    void clampUnit_whenValueBetweenZeroAndOne_returnsSameValue() {
        double result = MathUtils.clampUnit(MID_VALUE);

        assertEquals(MID_VALUE, result);
    }

    @Test
    void clampUnit_whenValueIsOne_returnsOne() {
        double result = MathUtils.clampUnit(ONE_VALUE);

        assertEquals(ONE_VALUE, result);
    }

    @Test
    void clampUnit_whenValueGreaterThanOne_returnsOne() {
        double result = MathUtils.clampUnit(ABOVE_ONE_VALUE);

        assertEquals(ONE_VALUE, result);
    }
}
