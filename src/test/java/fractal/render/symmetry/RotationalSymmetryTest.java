package fractal.render.symmetry;

import static org.junit.jupiter.api.Assertions.*;

import fractal.math.Point2D;
import org.junit.jupiter.api.Test;

class RotationalSymmetryTest {

    private static final int INVALID_LEVEL = 0;

    private static final int LEVEL_ONE = 1;

    private static final int LEVEL_FOUR = 4;
    private static final int INDEX_90_DEG = 1;

    private static final int INDEX_NEGATIVE = -1;
    private static final int INDEX_OUT_OF_RANGE = 4;

    private static final double X1 = 1.0;
    private static final double Y0 = 0.0;

    private static final double EXPECTED_X_AFTER_90 = 0.0;
    private static final double EXPECTED_Y_AFTER_90 = 1.0;

    private static final double EPS = 1e-9;

    @Test
    void constructor_whenLevelIsLessThanOne_throws() {
        assertThrows(IllegalArgumentException.class, () -> new RotationalSymmetry(INVALID_LEVEL));
    }

    @Test
    void rotate_whenIndexNegative_throws() {
        RotationalSymmetry symmetry = new RotationalSymmetry(LEVEL_FOUR);
        Point2D point = new Point2D(X1, Y0);

        assertThrows(IllegalArgumentException.class, () -> symmetry.rotate(point, INDEX_NEGATIVE));
    }

    @Test
    void rotate_whenIndexOutOfRange_throws() {
        RotationalSymmetry symmetry = new RotationalSymmetry(LEVEL_FOUR);
        Point2D point = new Point2D(X1, Y0);

        assertThrows(IllegalArgumentException.class, () -> symmetry.rotate(point, INDEX_OUT_OF_RANGE));
    }

    @Test
    void rotate_whenLevelIsOne_returnsSameInstance() {
        RotationalSymmetry symmetry = new RotationalSymmetry(LEVEL_ONE);
        Point2D point = new Point2D(X1, Y0);

        Point2D rotated = symmetry.rotate(point, 0);

        assertSame(point, rotated);
    }

    @Test
    void rotate_whenLevelIsFourAndIndexIsOne_rotates90Degrees() {
        RotationalSymmetry symmetry = new RotationalSymmetry(LEVEL_FOUR);
        Point2D point = new Point2D(X1, Y0);

        Point2D rotated = symmetry.rotate(point, INDEX_90_DEG);

        boolean ok =
                Math.abs(rotated.x() - EXPECTED_X_AFTER_90) < EPS && Math.abs(rotated.y() - EXPECTED_Y_AFTER_90) < EPS;

        assertTrue(ok);
    }
}
