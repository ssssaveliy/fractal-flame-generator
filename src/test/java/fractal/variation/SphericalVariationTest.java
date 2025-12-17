package fractal.variation;

import static org.junit.jupiter.api.Assertions.*;

import fractal.math.Point2D;
import org.junit.jupiter.api.Test;

class SphericalVariationTest {

    private static final double X = 2.0;
    private static final double Y = 0.0;

    private static final double R2 = 4.0;

    private static final double EXPECTED_X = X / R2;
    private static final double EXPECTED_Y = 0.0;

    private static final double EPS = 1e-9;

    @Test
    void apply_scalesPointByInverseRadiusSquared() {
        SphericalVariation variation = new SphericalVariation();
        Point2D input = new Point2D(X, Y);

        Point2D result = variation.apply(input);

        boolean ok = Math.abs(result.x() - EXPECTED_X) < EPS && Math.abs(result.y() - EXPECTED_Y) < EPS;

        assertTrue(ok);
    }
}
