package fractal.render.mapping;

import fractal.util.Constants;

public final class CoordinateMapper {

    private static final double PLANE_WIDTH = Constants.PLANE_MAX_X - Constants.PLANE_MIN_X;
    private static final double PLANE_HEIGHT = Constants.PLANE_MAX_Y - Constants.PLANE_MIN_Y;

    private CoordinateMapper() {}

    public static int mapToPixelX(double x, int width) {
        if (width <= 0) {
            throw new IllegalArgumentException("width must be positive");
        }
        if (x < Constants.PLANE_MIN_X || x > Constants.PLANE_MAX_X) {
            return -1;
        }

        double norm = (Constants.PLANE_MAX_X - x) / PLANE_WIDTH;
        int pixel = width - (int) Math.floor(norm * width);

        return clamp(pixel, width - 1);
    }

    public static int mapToPixelY(double y, int height) {
        if (height <= 0) {
            throw new IllegalArgumentException("height must be positive");
        }
        if (y < Constants.PLANE_MIN_Y || y > Constants.PLANE_MAX_Y) {
            return -1;
        }

        double norm = (Constants.PLANE_MAX_Y - y) / PLANE_HEIGHT;
        int pixel = height - (int) Math.floor(norm * height);

        return clamp(pixel, height - 1);
    }

    private static int clamp(int value, int max) {
        if (value < 0) {
            return 0;
        }
        return Math.min(value, max);
    }
}
