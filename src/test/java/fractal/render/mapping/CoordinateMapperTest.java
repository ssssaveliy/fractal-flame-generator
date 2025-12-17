package fractal.render.mapping;

import static org.junit.jupiter.api.Assertions.*;

import fractal.util.Constants;
import org.junit.jupiter.api.Test;

class CoordinateMapperTest {

    private static final int WIDTH = 100;
    private static final int HEIGHT = 80;

    private static final int INVALID_SIZE = 0;

    private static final double X_MIN = Constants.PLANE_MIN_X;
    private static final double X_MAX = Constants.PLANE_MAX_X;
    private static final double X_MID = (X_MIN + X_MAX) / 2.0;

    private static final double Y_MIN = Constants.PLANE_MIN_Y;
    private static final double Y_MAX = Constants.PLANE_MAX_Y;
    private static final double Y_MID = (Y_MIN + Y_MAX) / 2.0;

    private static final double OUTSIDE_X = X_MAX + 1.0;
    private static final double OUTSIDE_Y = Y_MAX + 1.0;

    @Test
    void mapToPixelX_whenWidthIsNonPositive_throws() {
        assertThrows(IllegalArgumentException.class, () -> CoordinateMapper.mapToPixelX(X_MID, INVALID_SIZE));
    }

    @Test
    void mapToPixelY_whenHeightIsNonPositive_throws() {
        assertThrows(IllegalArgumentException.class, () -> CoordinateMapper.mapToPixelY(Y_MID, INVALID_SIZE));
    }

    @Test
    void mapToPixelX_whenXOutsidePlane_returnsMinusOne() {
        int pixel = CoordinateMapper.mapToPixelX(OUTSIDE_X, WIDTH);

        assertEquals(-1, pixel);
    }

    @Test
    void mapToPixelY_whenYOutsidePlane_returnsMinusOne() {
        int pixel = CoordinateMapper.mapToPixelY(OUTSIDE_Y, HEIGHT);

        assertEquals(-1, pixel);
    }

    @Test
    void mapToPixelX_whenXAtMin_returnsZero() {
        int pixel = CoordinateMapper.mapToPixelX(X_MIN, WIDTH);

        assertEquals(0, pixel);
    }

    @Test
    void mapToPixelY_whenYAtMin_returnsZero() {
        int pixel = CoordinateMapper.mapToPixelY(Y_MIN, HEIGHT);

        assertEquals(0, pixel);
    }

    @Test
    void mapToPixelX_whenXAtMax_returnsLastPixel() {
        int pixel = CoordinateMapper.mapToPixelX(X_MAX, WIDTH);

        int expected = WIDTH - 1;

        assertEquals(expected, pixel);
    }

    @Test
    void mapToPixelY_whenYAtMax_returnsLastPixel() {
        int pixel = CoordinateMapper.mapToPixelY(Y_MAX, HEIGHT);

        int expected = HEIGHT - 1;

        assertEquals(expected, pixel);
    }

    @Test
    void mapToPixelX_whenXInMiddle_returnsValidPixel() {
        int pixel = CoordinateMapper.mapToPixelX(X_MID, WIDTH);

        boolean insideRange = pixel >= 0 && pixel < WIDTH;

        assertTrue(insideRange);
    }

    @Test
    void mapToPixelY_whenYInMiddle_returnsValidPixel() {
        int pixel = CoordinateMapper.mapToPixelY(Y_MID, HEIGHT);

        boolean insideRange = pixel >= 0 && pixel < HEIGHT;

        assertTrue(insideRange);
    }
}
