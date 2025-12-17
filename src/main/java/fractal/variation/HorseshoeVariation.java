package fractal.variation;

import fractal.math.Point2D;

public final class HorseshoeVariation implements Variation {

    private static final double EPSILON = 1e-12;

    public HorseshoeVariation() {}

    @Override
    public Point2D apply(Point2D input) {
        double x = input.x();
        double y = input.y();
        double r = Math.sqrt(x * x + y * y);
        double max = Math.max(r, EPSILON);
        return new Point2D((x - y) * (x + y) / max, 2.0 * x * y / max);
    }
}
