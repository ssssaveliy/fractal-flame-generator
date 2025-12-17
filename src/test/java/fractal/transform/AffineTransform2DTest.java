package fractal.transform;

import static org.junit.jupiter.api.Assertions.*;

import fractal.math.Point2D;
import org.junit.jupiter.api.Test;

class AffineTransform2DTest {

    private static final double A_ID = 1.0;
    private static final double B_ZERO = 0.0;
    private static final double C_ZERO = 0.0;
    private static final double D_ZERO = 0.0;
    private static final double E_ID = 1.0;
    private static final double F_ZERO = 0.0;

    private static final double X = 2.0;
    private static final double Y = 3.0;

    private static final double A = 2.0;
    private static final double B = 1.0;
    private static final double C = 5.0;
    private static final double D = -1.0;
    private static final double E = 3.0;
    private static final double F = 4.0;

    private static final double EXPECTED_X = A * X + B * Y + C;
    private static final double EXPECTED_Y = D * X + E * Y + F;

    private static final double EPS = 1e-9;

    @Test
    void apply_identityTransform_returnsSamePoint() {
        AffineTransform2D transform = new AffineTransform2D(A_ID, B_ZERO, C_ZERO, D_ZERO, E_ID, F_ZERO);

        Point2D result = transform.apply(new Point2D(X, Y));

        boolean ok = Math.abs(result.x() - X) < EPS && Math.abs(result.y() - Y) < EPS;

        assertTrue(ok);
    }

    @Test
    void apply_affineTransform_appliesFormulaCorrectly() {
        AffineTransform2D transform = new AffineTransform2D(A, B, C, D, E, F);

        Point2D result = transform.apply(new Point2D(X, Y));

        boolean ok = Math.abs(result.x() - EXPECTED_X) < EPS && Math.abs(result.y() - EXPECTED_Y) < EPS;

        assertTrue(ok);
    }
}
