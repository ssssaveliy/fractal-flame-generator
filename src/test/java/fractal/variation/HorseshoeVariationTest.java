package fractal.variation;

import static org.junit.jupiter.api.Assertions.*;

import fractal.math.Point2D;
import org.junit.jupiter.api.Test;

class HorseshoeVariationTest {

    private static final double EPS = 1e-9;

    @Test
    void apply_withUnitX_returnsExpectedPoint() {
        HorseshoeVariation variation = new HorseshoeVariation();
        Point2D input = new Point2D(1.0, 0.0);

        Point2D result = variation.apply(input);

        boolean ok = Math.abs(result.x() - 1.0) < EPS && Math.abs(result.y() - 0.0) < EPS;

        assertTrue(ok);
    }

    @Test
    void apply_withZeroVector_doesNotProduceNaN() {
        HorseshoeVariation variation = new HorseshoeVariation();
        Point2D input = new Point2D(0.0, 0.0);

        Point2D result = variation.apply(input);

        boolean ok = !Double.isNaN(result.x())
                && !Double.isNaN(result.y())
                && !Double.isInfinite(result.x())
                && !Double.isInfinite(result.y());

        assertTrue(ok);
    }
}
