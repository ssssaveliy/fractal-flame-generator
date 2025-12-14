package fractal.variation;

import fractal.math.Vec2;

public final class HorseshoeVariation implements Variation {

    private static final double EPSILON = 1e-12;

    public HorseshoeVariation() {}

    @Override
    public Vec2 apply(Vec2 input) {
        double x = input.x();
        double y = input.y();
        double r = Math.sqrt(x * x + y * y);
        double denom = Math.max(r, EPSILON);
        return new Vec2((x - y) * (x + y) / denom, 2.0 * x * y / denom);
    }
}
