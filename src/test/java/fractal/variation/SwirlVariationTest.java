package fractal.variation;

import static org.junit.jupiter.api.Assertions.*;

import fractal.math.Point2D;
import org.junit.jupiter.api.Test;

class SwirlVariationTest {

    private static final double X = 1.0;
    private static final double Y = 0.0;

    private static final double R2 = 1.0;

    private static final double SIN = Math.sin(R2);
    private static final double COS = Math.cos(R2);

    private static final double EXPECTED_X = X * SIN - Y * COS;
    private static final double EXPECTED_Y = X * COS + Y * SIN;

    private static final double EPS = 1e-9;

    @Test
    void apply_rotatesPointUsingSinCosOfRadiusSquared() {
        SwirlVariation variation = new SwirlVariation();
        Point2D input = new Point2D(X, Y);

        Point2D result = variation.apply(input);

        boolean ok = Math.abs(result.x() - EXPECTED_X) < EPS && Math.abs(result.y() - EXPECTED_Y) < EPS;

        assertTrue(ok);
    }
}
