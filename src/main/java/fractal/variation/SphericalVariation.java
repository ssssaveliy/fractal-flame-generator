package fractal.variation;

import fractal.math.Point2D;

public final class SphericalVariation implements Variation {

    private static final double EPSILON = 1e-12;

    public SphericalVariation() {}

    @Override
    public Point2D apply(Point2D input) {
        double x = input.x();
        double y = input.y();
        double r2 = x * x + y * y;
        double denom = Math.max(r2, EPSILON);
        return new Point2D(x / denom, y / denom);
    }
}
