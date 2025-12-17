package fractal.variation;

import static org.junit.jupiter.api.Assertions.*;

import fractal.math.Point2D;
import org.junit.jupiter.api.Test;

class LinearVariationTest {

    private static final double X = 1.25;
    private static final double Y = -0.75;

    @Test
    void apply_returnsSamePointInstance() {
        LinearVariation variation = new LinearVariation();
        Point2D input = new Point2D(X, Y);

        Point2D result = variation.apply(input);

        assertSame(input, result);
    }
}
